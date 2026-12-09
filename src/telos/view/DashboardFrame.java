
package telos.view;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class DashboardFrame extends JFrame {

    // SAME COLOURS AS LANDING PAGE
    private final Color PINK = Color.decode("#F1557A");
    private final Color DARK = new Color(30, 27, 55);
    private final Color MUTED = new Color(112, 105, 145);
    private final Color BG = new Color(250, 248, 255);
    private final Color SOFT = new Color(243, 240, 252);
    private final Color WHITE = Color.WHITE;

    private final int userId;

    public DashboardFrame(int userId) {

        this.userId = userId;

        setTitle("TELOS | Dashboard");
        setSize(1200, 750);
        setMinimumSize(new Dimension(1000, 650));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel main = new JPanel(new BorderLayout());
        main.setBackground(BG);

        // MAIN AREA
        JPanel dashboard = new JPanel(new BorderLayout());
        dashboard.setBackground(BG);

        // CARD LAYOUT FOR SWITCHING SCREENS
        CardLayout cardLayout = new CardLayout();

        JPanel contentArea = new JPanel(cardLayout);
        contentArea.setBackground(BG);

        // DASHBOARD HOME
        JPanel content = new JPanel();
        content.setOpaque(false);

        // MY TASKS PANEL
        MyTasksPanel myTasksPanel = new MyTasksPanel(userId);

        // ADD TASK PANEL
        AddTaskPanel addTaskPanel = new AddTaskPanel(
                userId,

                // When task is added
                () -> {
                    myTasksPanel.loadTasks();
                    cardLayout.show(contentArea, "myTasks");
                },

                // When cancel is clicked
                () -> cardLayout.show(contentArea, "dashboard")
        );

        // ADD ALL SCREENS
        contentArea.add(content, "dashboard");
        contentArea.add(addTaskPanel, "addTask");
        contentArea.add(myTasksPanel, "myTasks");

        // TOP NAVIGATION
        dashboard.add(createTopNav(
                () -> cardLayout.show(contentArea, "addTask")
        ), BorderLayout.NORTH);

        dashboard.add(contentArea, BorderLayout.CENTER);

        // SIDEBAR
        main.add(createSidebar(
                () -> {
                    myTasksPanel.loadTasks();
                    cardLayout.show(contentArea, "myTasks");
                }
        ), BorderLayout.WEST);

        main.add(dashboard, BorderLayout.CENTER);

        setContentPane(main);
        setVisible(true);
    }


    // SIDEBAR
    private JPanel createSidebar(Runnable onMyTasks) {

        JPanel sidebar = new JPanel();

        sidebar.setBackground(DARK);
        sidebar.setPreferredSize(new Dimension(120, 0));
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));

        // TELOS LOGO
        JLabel logo = new JLabel("✦ TELOS");

        logo.setFont(new Font("SansSerif", Font.BOLD, 20));
        logo.setForeground(WHITE);
        logo.setAlignmentX(Component.CENTER_ALIGNMENT);

        sidebar.add(Box.createVerticalStrut(28));
        sidebar.add(logo);
        sidebar.add(Box.createVerticalStrut(45));

        // DASHBOARD
        sidebar.add(createSideButton("◷", "Dashboard", true));

        // MY TASKS
        JButton myTasksButton = createSideButton(
                "✓", "My Tasks", false
        );

        myTasksButton.addActionListener(e -> onMyTasks.run());

        sidebar.add(myTasksButton);

        // OTHER NAVIGATION
        sidebar.add(createSideButton("⚑", "Challenges", false));
        sidebar.add(createSideButton("♛", "Leaderboard", false));
        sidebar.add(createSideButton("▦", "Overview", false));

        sidebar.add(Box.createVerticalGlue());

        return sidebar;
    }


    // SIDEBAR NAVIGATION BUTTON
    private JButton createSideButton(
            String icon, String tooltip, boolean selected) {

        JButton button = new JButton(icon) {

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
                            5, 2, getWidth() - 10,
                            getHeight() - 4, 20, 20
                    );
                }

                g2.dispose();

                super.paintComponent(g);
            }
        };

        button.setFont(new Font("SansSerif", Font.BOLD, 22));
        button.setForeground(selected ? PINK : MUTED);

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


    // TOP NAVIGATION
    private JPanel createTopNav(Runnable onNewTask) {

        JPanel topNav = new JPanel(new BorderLayout());

        topNav.setOpaque(false);
        topNav.setBorder(new EmptyBorder(30, 40, 25, 40));

        // DASHBOARD TITLE
        JLabel heading = new JLabel("Dashboard");

        heading.setFont(new Font("SansSerif", Font.BOLD, 36));
        heading.setForeground(DARK);

        // WELCOME MESSAGE
        RoundedPanel welcomePanel = new RoundedPanel(WHITE);

        welcomePanel.setLayout(new BorderLayout());
        welcomePanel.setBorder(new EmptyBorder(13, 25, 13, 25));

        JLabel welcome = new JLabel("Welcome back, Explorer");

        welcome.setFont(new Font("SansSerif", Font.BOLD, 15));
        welcome.setForeground(DARK);

        welcomePanel.add(welcome, BorderLayout.CENTER);

        // NEW TASK BUTTON
        RoundedButton newTask = new RoundedButton("New Task");

        newTask.addActionListener(e -> onNewTask.run());

        // RIGHT SECTION
        JPanel rightSection = new JPanel(
                new FlowLayout(FlowLayout.RIGHT, 18, 0)
        );

        rightSection.setOpaque(false);

        rightSection.add(welcomePanel);
        rightSection.add(newTask);

        topNav.add(heading, BorderLayout.WEST);
        topNav.add(rightSection, BorderLayout.EAST);

        return topNav;
    }


    // ROUNDED PANEL
    private class RoundedPanel extends JPanel {

        private final Color color;

        RoundedPanel(Color color) {
            this.color = color;
            setOpaque(false);
        }

        @Override
        protected void paintComponent(Graphics g) {

            Graphics2D g2 = (Graphics2D) g.create();

            g2.setRenderingHint(
                    RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON
            );

            g2.setColor(color);

            g2.fillRoundRect(
                    0, 0, getWidth(), getHeight(), 30, 30
            );

            g2.dispose();

            super.paintComponent(g);
        }
    }


    // ROUNDED BUTTON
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
