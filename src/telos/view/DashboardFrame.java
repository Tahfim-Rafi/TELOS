
package telos.view;

import telos.dao.UserDAO;
import telos.dao.TaskDAO;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.sql.SQLException;

public class DashboardFrame extends JFrame {

    // COLOURS
    private final Color PINK = Color.decode("#F1557A");
    private final Color DARK = new Color(30, 27, 55);
    private final Color MUTED = new Color(112, 105, 145);
    private final Color BG = new Color(250, 248, 255);
    private final Color SOFT = new Color(243, 240, 252);
    private final Color WHITE = Color.WHITE;

    private final int userId;

    private final UserDAO userDAO = new UserDAO();
    private final TaskDAO taskDAO = new TaskDAO();

    private CardLayout cardLayout;
    private JPanel contentArea;

    private MyTasksPanel myTasksPanel;

    private SidebarButton dashboardButton;
    private SidebarButton myTasksButton;

    private JLabel usernameLabel;
    private JLabel xpLabel;
    private JLabel taskCountLabel;
    private JProgressBar progressBar;

    public DashboardFrame(int userId) {

        this.userId = userId;

        setTitle("TELOS | Dashboard");
        setSize(1200, 750);
        setMinimumSize(new Dimension(1000, 650));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel main = new JPanel(new BorderLayout());
        main.setBackground(BG);

        // CONTENT AREA
        cardLayout = new CardLayout();
        contentArea = new JPanel(cardLayout);
        contentArea.setBackground(BG);

        // CREATE PANELS
        myTasksPanel = new MyTasksPanel(userId);

        JPanel dashboardHome = createDashboardHome();

        AddTaskPanel addTaskPanel = new AddTaskPanel(
                userId,

                // After adding a task
                () -> {
                    myTasksPanel.loadTasks();
                    refreshDashboard();
                    showMyTasks();
                },

                // Cancel
                this::showDashboard
        );

        contentArea.add(dashboardHome, "dashboard");
        contentArea.add(myTasksPanel, "myTasks");
        contentArea.add(addTaskPanel, "addTask");

        // MAIN CONTENT
        JPanel mainContent = new JPanel(new BorderLayout());
        mainContent.setBackground(BG);

        mainContent.add(createTopNav(), BorderLayout.NORTH);
        mainContent.add(contentArea, BorderLayout.CENTER);

        // SIDEBAR
        main.add(createSidebar(), BorderLayout.WEST);
        main.add(mainContent, BorderLayout.CENTER);

        setContentPane(main);

        // INITIAL DASHBOARD
        refreshDashboard();
        cardLayout.show(contentArea, "dashboard");

        setVisible(true);
    }

    // =========================
    // SIDEBAR
    // =========================

    private JPanel createSidebar() {

        JPanel sidebar = new JPanel();
        sidebar.setBackground(DARK);
        sidebar.setPreferredSize(new Dimension(120, 0));
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));

        JLabel logo = new JLabel("✦ TELOS");
        logo.setFont(new Font("SansSerif", Font.BOLD, 20));
        logo.setForeground(WHITE);
        logo.setAlignmentX(Component.CENTER_ALIGNMENT);

        sidebar.add(Box.createVerticalStrut(28));
        sidebar.add(logo);
        sidebar.add(Box.createVerticalStrut(45));

        // DASHBOARD
        dashboardButton = createSideButton("◷", "Dashboard");
        dashboardButton.setSelectedState(true);
        dashboardButton.addActionListener(e -> showDashboard());

        sidebar.add(dashboardButton);

        // MY TASKS
        myTasksButton = createSideButton("✓", "My Tasks");
        myTasksButton.addActionListener(e -> showMyTasks());

        sidebar.add(myTasksButton);

        // OTHER NAVIGATION - PLACEHOLDERS
//        sidebar.add(createSideButton("⚑", "Challenges"));
        sidebar.add(createSideButton("♛", "Leaderboard"));
//        sidebar.add(createSideButton("▦", "Overview"));

        sidebar.add(Box.createVerticalGlue());

        return sidebar;
    }

    private SidebarButton createSideButton(String icon, String tooltip) {

        SidebarButton button = new SidebarButton(icon);

        button.setFont(new Font("SansSerif", Font.BOLD, 22));
        button.setForeground(MUTED);

        button.setOpaque(false);
        button.setContentAreaFilled(false);
        button.setBorderPainted(false);
        button.setFocusPainted(false);

        button.setToolTipText(tooltip);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));

        button.setPreferredSize(new Dimension(65, 55));
        button.setMaximumSize(new Dimension(75, 55));
        button.setAlignmentX(Component.CENTER_ALIGNMENT);

        return button;
    }

    private class SidebarButton extends JButton {

        private boolean selected = false;

        SidebarButton(String icon) {
            super(icon);
        }

        public void setSelectedState(boolean selected) {

            this.selected = selected;
            setForeground(selected ? PINK : MUTED);
            repaint();
        }

        @Override
        protected void paintComponent(Graphics g) {

            Graphics2D g2 = (Graphics2D) g.create();

            g2.setRenderingHint(
                    RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON
            );

            if (selected || getModel().isRollover()) {

                g2.setColor(
                        selected ? SOFT : new Color(65, 60, 91)
                );

                g2.fillRoundRect(
                        5, 2,
                        getWidth() - 10,
                        getHeight() - 4,
                        20, 20
                );
            }

            g2.dispose();

            super.paintComponent(g);
        }
    }

    private void setActiveSidebarButton(SidebarButton selected) {

        dashboardButton.setSelectedState(selected == dashboardButton);
        myTasksButton.setSelectedState(selected == myTasksButton);
    }

    // =========================
    // NAVIGATION
    // =========================

    private void showDashboard() {

        refreshDashboard();

        cardLayout.show(contentArea, "dashboard");
        setActiveSidebarButton(dashboardButton);
    }

    private void showMyTasks() {

        myTasksPanel.loadTasks();

        cardLayout.show(contentArea, "myTasks");
        setActiveSidebarButton(myTasksButton);
    }

    // =========================
    // DASHBOARD HOME
    // =========================

    private JPanel createDashboardHome() {

        JPanel home = new JPanel();
        home.setBackground(BG);
        home.setLayout(new BoxLayout(home, BoxLayout.Y_AXIS));
        home.setBorder(new EmptyBorder(15, 35, 30, 35));

        // WELCOME CARD
        RoundedPanel welcomeCard = new RoundedPanel(WHITE);
        welcomeCard.setLayout(new BoxLayout(welcomeCard, BoxLayout.Y_AXIS));
        welcomeCard.setBorder(new EmptyBorder(22, 25, 22, 25));
        welcomeCard.setMaximumSize(
                new Dimension(Integer.MAX_VALUE, 115)
        );
        welcomeCard.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel smallHeading = new JLabel("WELCOME BACK");
        smallHeading.setFont(new Font("SansSerif", Font.BOLD, 11));
        smallHeading.setForeground(MUTED);

        usernameLabel = new JLabel("Hello, Explorer!");
        usernameLabel.setFont(new Font("SansSerif", Font.BOLD, 25));
        usernameLabel.setForeground(DARK);

        JLabel subtitle = new JLabel(
                "Ready to make today productive?"
        );
        subtitle.setFont(new Font("SansSerif", Font.PLAIN, 13));
        subtitle.setForeground(MUTED);

        welcomeCard.add(smallHeading);
        welcomeCard.add(Box.createVerticalStrut(5));
        welcomeCard.add(usernameLabel);
        welcomeCard.add(Box.createVerticalStrut(4));
        welcomeCard.add(subtitle);

        home.add(welcomeCard);
        home.add(Box.createVerticalStrut(20));

        // STATISTICS CARDS
        JPanel stats = new JPanel(new GridLayout(1, 2, 18, 0));
        stats.setOpaque(false);
        stats.setMaximumSize(
                new Dimension(Integer.MAX_VALUE, 185)
        );
        stats.setAlignmentX(Component.LEFT_ALIGNMENT);

        // XP CARD
        GradientPanel xpCard = new GradientPanel();
        xpCard.setLayout(new BoxLayout(xpCard, BoxLayout.Y_AXIS));
        xpCard.setBorder(new EmptyBorder(22, 25, 22, 25));

        JLabel xpHeading = new JLabel("YOUR TOTAL XP");
        xpHeading.setFont(new Font("SansSerif", Font.BOLD, 12));
        xpHeading.setForeground(WHITE);

        xpLabel = new JLabel("0 XP");
        xpLabel.setFont(new Font("SansSerif", Font.BOLD, 34));
        xpLabel.setForeground(WHITE);

        JLabel xpDescription = new JLabel(
                "Keep completing tasks to earn more."
        );
        xpDescription.setFont(new Font("SansSerif", Font.PLAIN, 12));
        xpDescription.setForeground(WHITE);

        xpCard.add(xpHeading);
        xpCard.add(Box.createVerticalStrut(12));
        xpCard.add(xpLabel);
        xpCard.add(Box.createVerticalStrut(8));
        xpCard.add(xpDescription);

        // TASK PROGRESS CARD
        RoundedPanel progressCard = new RoundedPanel(WHITE);
        progressCard.setLayout(new BoxLayout(progressCard, BoxLayout.Y_AXIS));
        progressCard.setBorder(new EmptyBorder(22, 25, 22, 25));

        JLabel progressHeading = new JLabel("YOUR PROGRESS");
        progressHeading.setFont(
                new Font("SansSerif", Font.BOLD, 12)
        );
        progressHeading.setForeground(MUTED);

        taskCountLabel = new JLabel("0 of 0 tasks completed");
        taskCountLabel.setFont(
                new Font("SansSerif", Font.BOLD, 19)
        );
        taskCountLabel.setForeground(DARK);

        progressBar = new JProgressBar(0, 100);
        progressBar.setValue(0);
        progressBar.setPreferredSize(new Dimension(200, 12));
        progressBar.setMaximumSize(
                new Dimension(Integer.MAX_VALUE, 12)
        );
        progressBar.setForeground(PINK);
        progressBar.setBackground(SOFT);
        progressBar.setBorderPainted(false);
        progressBar.setStringPainted(false);

        JLabel progressDescription = new JLabel(
                "Every completed task counts."
        );
        progressDescription.setFont(
                new Font("SansSerif", Font.PLAIN, 12)
        );
        progressDescription.setForeground(MUTED);

        progressCard.add(progressHeading);
        progressCard.add(Box.createVerticalStrut(17));
        progressCard.add(taskCountLabel);
        progressCard.add(Box.createVerticalStrut(15));
        progressCard.add(progressBar);
        progressCard.add(Box.createVerticalStrut(12));
        progressCard.add(progressDescription);

        stats.add(xpCard);
        stats.add(progressCard);

        home.add(stats);
        home.add(Box.createVerticalStrut(25));

        // VIEW YOUR TASKS GRADIENT SECTION
        GradientButton viewTasksButton = new GradientButton(
                "<html><div style='text-align:left;'>"
                        + "<span style='font-size:19pt;'>View Your Tasks →</span>"
                        + "<br><span style='font-size:10pt;'>"
                        + "Check your tasks and keep making progress."
                        + "</span></div></html>"
        );

        viewTasksButton.setPreferredSize(
                new Dimension(500, 105)
        );
        viewTasksButton.setMaximumSize(
                new Dimension(Integer.MAX_VALUE, 105)
        );
        viewTasksButton.setAlignmentX(Component.LEFT_ALIGNMENT);
        viewTasksButton.addActionListener(e -> showMyTasks());

        home.add(viewTasksButton);

        return home;
    }

    // =========================
    // REFRESH DASHBOARD DATA
    // =========================

    private void refreshDashboard() {

        try {

            String username = userDAO.getUsername(userId);
            int totalXP = userDAO.getTotalXP(userId);

            int[] taskCounts = taskDAO.getTaskCounts(userId);

            int totalTasks = taskCounts[0];
            int completedTasks = taskCounts[1];

            usernameLabel.setText("Hello, " + username + "!");
            xpLabel.setText(String.format("%,d XP", totalXP));

            taskCountLabel.setText(
                    completedTasks + " of "
                            + totalTasks + " tasks completed"
            );

            int percentage = totalTasks == 0
                    ? 0
                    : (completedTasks * 100 / totalTasks);

            progressBar.setValue(percentage);

        } catch (SQLException e) {

            e.printStackTrace();

            JOptionPane.showMessageDialog(
                    this,
                    "Could not load dashboard information."
            );
        }
    }

    // =========================
    // TOP NAVIGATION
    // =========================

    private JPanel createTopNav() {

        JPanel topNav = new JPanel(new BorderLayout());
        topNav.setOpaque(false);
        topNav.setBorder(new EmptyBorder(30, 35, 15, 35));

        JLabel heading = new JLabel("Dashboard");
        heading.setFont(new Font("SansSerif", Font.BOLD, 34));
        heading.setForeground(DARK);

        RoundedButton newTask = new RoundedButton("New Task");
        newTask.addActionListener(
                e -> cardLayout.show(contentArea, "addTask")
        );

        topNav.add(heading, BorderLayout.WEST);
        topNav.add(newTask, BorderLayout.EAST);

        return topNav;
    }

    // =========================
    // ROUNDED PANEL
    // =========================

    private class RoundedPanel extends JPanel {

        private final Color color;

        RoundedPanel(Color color) {
            this.color = color;
            setOpaque(false);
        }

        @Override
        protected void paintComponent(Graphics g) {

            super.paintComponent(g);

            Graphics2D g2 = (Graphics2D) g.create();

            g2.setRenderingHint(
                    RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON
            );

            g2.setColor(color);
            g2.fillRoundRect(
                    0, 0, getWidth(), getHeight(), 28, 28
            );

            g2.dispose();
        }
    }

    // =========================
    // GRADIENT PANEL
    // =========================

    private class GradientPanel extends JPanel {

        GradientPanel() {
            setOpaque(false);
        }

        @Override
        protected void paintComponent(Graphics g) {

            super.paintComponent(g);

            Graphics2D g2 = (Graphics2D) g.create();

            g2.setRenderingHint(
                    RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON
            );

            GradientPaint gradient = new GradientPaint(
                    0, 0, new Color(248, 135, 99),
                    getWidth(), getHeight(), PINK
            );

            g2.setPaint(gradient);

            g2.fillRoundRect(
                    0, 0, getWidth(), getHeight(), 28, 28
            );

            g2.dispose();
        }
    }

    // =========================
    // GRADIENT BUTTON
    // =========================

    private class GradientButton extends JButton {

        GradientButton(String text) {

            super(text);

            setFont(new Font("SansSerif", Font.BOLD, 16));
            setForeground(WHITE);
            setHorizontalAlignment(SwingConstants.LEFT);

            setBorder(new EmptyBorder(20, 25, 20, 25));
            setContentAreaFilled(false);
            setBorderPainted(false);
            setFocusPainted(false);

            setCursor(new Cursor(Cursor.HAND_CURSOR));
        }

        @Override
        protected void paintComponent(Graphics g) {

            Graphics2D g2 = (Graphics2D) g.create();

            g2.setRenderingHint(
                    RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON
            );

            GradientPaint gradient = new GradientPaint(
                    0, 0, new Color(248, 135, 99),
                    getWidth(), getHeight(), PINK
            );

            g2.setPaint(gradient);

            g2.fillRoundRect(
                    0, 0, getWidth(), getHeight(), 28, 28
            );

            g2.dispose();

            super.paintComponent(g);
        }
    }

    // =========================
    // ROUNDED BUTTON
    // =========================

    private class RoundedButton extends JButton {

        RoundedButton(String text) {

            super(text);

            setFont(new Font("SansSerif", Font.BOLD, 14));
            setForeground(WHITE);

            setFocusPainted(false);
            setBorderPainted(false);
            setContentAreaFilled(false);

            setBorder(new EmptyBorder(14, 27, 14, 27));
            setCursor(new Cursor(Cursor.HAND_CURSOR));
        }

        @Override
        protected void paintComponent(Graphics g) {

            Graphics2D g2 = (Graphics2D) g.create();

            g2.setRenderingHint(
                    RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON
            );

            g2.setColor(
                    getModel().isRollover()
                            ? PINK.darker()
                            : DARK
            );

            g2.fillRoundRect(
                    0, 0, getWidth(), getHeight(), 30, 30
            );

            g2.dispose();

            super.paintComponent(g);
        }
    }
}
