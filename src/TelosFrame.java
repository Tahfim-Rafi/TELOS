// TelosFrame.java
// The only window of the app. It extends JFrame (inheritance).
// New look: soft grey background, white rounded cards, pastel stat cards, pill buttons.
import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.Scanner;

public class TelosFrame extends JFrame {

    // Colours
    private Color BG = new Color(236, 234, 229);       // warm light grey
    private Color CARD = Color.WHITE;
    private Color FIELD = new Color(240, 238, 234);    // input boxes
    private Color DARK = new Color(28, 28, 30);
    private Color MUTED = new Color(135, 132, 128);
    private Color ROSE = new Color(222, 172, 180);
    private Color LAVENDER = new Color(200, 192, 228);
    private Color AMBER = new Color(238, 200, 134);
    private Color MINT = new Color(166, 212, 204);

    //Data
    private ArrayList<Task> tasks = new ArrayList<>();
    private int totalXp = 0;

    //Components we need to use later
    private JTextField titleField;
    private JTextField daysField;
    private JCheckBox importantBox;
    private DefaultListModel<String> listModel = new DefaultListModel<>();
    private JList<String> taskList = new JList<>(listModel);
    private JLabel xpLabel;
    private JLabel totalLabel;
    private JLabel doneLabel;
    private JLabel leftLabel;

    public TelosFrame() {
        setTitle("TELOS");
        getContentPane().setPreferredSize(new Dimension(1000, 660));
        pack();                                   // inside area is exactly 1000 x 660
        setLayout(null);                          // we place items with setBounds(x, y, w, h)
        setResizable(false);
        setLocationRelativeTo(null);              // centre of screen
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        getContentPane().setBackground(BG);

        //TOP: logo + headline
        JLabel logo = makeLabel("TELOS", 20, true, DARK);
        logo.setBounds(40, 24, 200, 28);
        add(logo);

        JLabel tagline = makeLabel("Procrastinating? It's so last season!", 13, false, MUTED);
        tagline.setHorizontalAlignment(SwingConstants.RIGHT);
        tagline.setBounds(630, 28, 330, 20);
        add(tagline);

        JLabel headline = makeLabel("<html>Let's be real...<br>you forget stuff.<br>We don't.</html>", 32, false, DARK);
        headline.setBounds(40, 70, 560, 130);
        add(headline);

        // ================= STAT CARDS (pastel) =================
        xpLabel = makeStatCard("Total XP", ROSE, 40);
        totalLabel = makeStatCard("Tasks", LAVENDER, 183);
        doneLabel = makeStatCard("Done", AMBER, 326);
        leftLabel = makeStatCard("Left", MINT, 469);

        //TODAY'S TASKS
        JLabel listHeading = makeLabel("Today's Tasks", 18, true, DARK);
        listHeading.setBounds(40, 330, 300, 25);
        add(listHeading);

        RoundPanel listCard = new RoundPanel(CARD, 28);
        listCard.setBounds(40, 365, 560, 215);
        add(listCard);

        taskList.setFont(new Font("SansSerif", Font.PLAIN, 15));
        taskList.setForeground(DARK);
        taskList.setFixedCellHeight(36);
        taskList.setSelectionBackground(new Color(236, 232, 248));
        taskList.setSelectionForeground(DARK);
        taskList.setBorder(BorderFactory.createEmptyBorder(0, 8, 0, 8));

        JScrollPane scroll = new JScrollPane(taskList);
        scroll.setBorder(null);
        scroll.getViewport().setBackground(CARD);
        scroll.setBounds(14, 12, 532, 191);
        listCard.add(scroll);

        JButton doneButton = new RoundButton("Mark as Done", DARK, Color.WHITE);
        doneButton.setBounds(40, 596, 170, 44);
        add(doneButton);

        JButton deleteButton = new RoundButton("Delete", CARD, DARK);
        deleteButton.setBounds(222, 596, 120, 44);
        add(deleteButton);

        // ADD TASK CARD (right side)
        RoundPanel addCard = new RoundPanel(CARD, 32);
        addCard.setBounds(630, 70, 330, 570);
        add(addCard);

        JLabel addHeading = makeLabel("Add Task", 20, true, DARK);
        addHeading.setBounds(24, 22, 280, 28);
        addCard.add(addHeading);

        JLabel titleLabel = makeLabel("What do you want to get done?", 13, false, MUTED);
        titleLabel.setBounds(24, 68, 280, 20);
        addCard.add(titleLabel);
        titleField = makeField(addCard, 24, 92, 282);

        JLabel daysLabel = makeLabel("How many days?", 13, false, MUTED);
        daysLabel.setBounds(24, 152, 280, 20);
        addCard.add(daysLabel);
        daysField = makeField(addCard, 24, 176, 282);

        importantBox = new JCheckBox("  Mark as important (2x XP)");
        importantBox.setFont(new Font("SansSerif", Font.PLAIN, 14));
        importantBox.setForeground(DARK);
        importantBox.setOpaque(false);
        importantBox.setFocusPainted(false);
        importantBox.setBounds(20, 236, 286, 30);
        addCard.add(importantBox);

        // Small pastel tip card
        RoundPanel tip = new RoundPanel(LAVENDER, 24);
        tip.setBounds(24, 290, 282, 110);
        addCard.add(tip);
        JLabel tipText = makeLabel("<html><b>Tip</b><br>Longer tasks earn more XP.<br>Important tasks earn double.</html>", 13, false, DARK);
        tipText.setBounds(18, 14, 250, 80);
        tip.add(tipText);

        JButton addButton = new RoundButton("Create Task", DARK, Color.WHITE);
        addButton.setBounds(24, 496, 282, 50);
        addCard.add(addButton);

        // What each button does (unchanged)
        addButton.addActionListener(e -> addTask());
        doneButton.addActionListener(e -> markDone());
        deleteButton.addActionListener(e -> deleteTask());

        refresh();
        setVisible(true);
    }

    // CORE FUNCTIONS (same as before)

    // Reads the inputs and creates a Task or an ImportantTask
    private void addTask() {
        String title = titleField.getText().trim();
        if (title.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please type a task title.");
            return;
        }

        // Scanner reads the text from the Days box
        Scanner scanner = new Scanner(daysField.getText());
        if (!scanner.hasNextInt()) {
            JOptionPane.showMessageDialog(this, "Days must be a number, like 3.");
            return;
        }
        int days = scanner.nextInt();

        Task task;
        if (importantBox.isSelected()) {
            task = new ImportantTask(title, days);   // a child object in a Task variable
        } else {
            task = new Task(title, days);
        }
        tasks.add(task);

        titleField.setText("");
        daysField.setText("");
        importantBox.setSelected(false);
        refresh();
    }

    private void markDone() {
        int index = taskList.getSelectedIndex();   // -1 = nothing selected
        if (index == -1) {
            JOptionPane.showMessageDialog(this, "Click a task first.");
            return;
        }

        Task task = tasks.get(index);
        if (task.isDone()) {
            JOptionPane.showMessageDialog(this, "Already done!");
            return;
        }

        task.markDone();
        totalXp = totalXp + task.getXp();   // Task or ImportantTask version runs automatically
        JOptionPane.showMessageDialog(this, "Great job! +" + task.getXp() + " XP");
        refresh();
    }

    private void deleteTask() {
        int index = taskList.getSelectedIndex();
        if (index == -1) {
            JOptionPane.showMessageDialog(this, "Click a task first.");
            return;
        }
        tasks.remove(index);
        refresh();
    }

    // Redraws the list and the four stat cards
    private void refresh() {
        listModel.clear();
        int done = 0;
        for (Task t : tasks) {
            listModel.addElement(t.toString());
            if (t.isDone()) {
                done++;
            }
        }
        xpLabel.setText("" + totalXp);
        totalLabel.setText("" + tasks.size());
        doneLabel.setText("" + done);
        leftLabel.setText("" + (tasks.size() - done));
    }

    //UI HELPERS

    private JLabel makeLabel(String text, int size, boolean bold, Color color) {
        JLabel label = new JLabel(text);
        label.setFont(new Font("SansSerif", bold ? Font.BOLD : Font.PLAIN, size));
        label.setForeground(color);
        return label;
    }

    // Makes one pastel card and returns the big number label inside it
    private JLabel makeStatCard(String title, Color color, int x) {
        RoundPanel card = new RoundPanel(color, 26);
        card.setBounds(x, 215, 130, 95);
        add(card);

        JLabel titleLabel = makeLabel(title, 13, false, DARK);
        titleLabel.setBounds(16, 12, 110, 20);
        card.add(titleLabel);

        JLabel number = makeLabel("0", 30, true, DARK);
        number.setBounds(16, 42, 110, 40);
        card.add(number);

        return number;
    }

    // A text box sitting inside a soft rounded grey box
    private JTextField makeField(JPanel parent, int x, int y, int width) {
        RoundPanel box = new RoundPanel(FIELD, 20);
        box.setBounds(x, y, width, 44);
        parent.add(box);

        JTextField field = new JTextField();
        field.setFont(new Font("SansSerif", Font.PLAIN, 15));
        field.setForeground(DARK);
        field.setBackground(FIELD);
        field.setBorder(null);
        field.setBounds(14, 0, width - 28, 44);
        box.add(field);

        return field;
    }



    // A JPanel with rounded corners
    static class RoundPanel extends JPanel {
        private int radius;

        RoundPanel(Color color, int radius) {
            super(null);              // no layout, we use setBounds inside it too
            this.radius = radius;
            setBackground(color);
            setOpaque(false);         // we paint the background ourselves
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(getBackground());
            g2.fillRoundRect(0, 0, getWidth(), getHeight(), radius, radius);
            g2.dispose();
            super.paintComponent(g);
        }
    }

    // A pill-shaped JButton
    static class RoundButton extends JButton {

        RoundButton(String text, Color background, Color textColor) {
            super(text);
            setBackground(background);
            setForeground(textColor);
            setFont(new Font("SansSerif", Font.BOLD, 14));
            setFocusPainted(false);
            setBorderPainted(false);
            setContentAreaFilled(false);   // we paint the background ourselves
            setCursor(new Cursor(Cursor.HAND_CURSOR));
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            Color color = getModel().isPressed() ? getBackground().darker() : getBackground();
            g2.setColor(color);
            g2.fillRoundRect(0, 0, getWidth(), getHeight(), getHeight(), getHeight());
            g2.dispose();
            super.paintComponent(g);       // draws the text on top
        }
    }
}
