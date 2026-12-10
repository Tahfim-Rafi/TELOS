// TelosFrame.java
// The only window of the app. It extends JFrame (inheritance).
import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.Scanner;

public class TelosFrame extends JFrame {

    // Colours
    private Color BG = new Color(245, 242, 255);   // light lavender
    private Color NAVY = new Color(30, 27, 55);
    private Color PINK = new Color(241, 85, 122);
    private Color GREY = new Color(112, 105, 145);

    // Data
    private ArrayList<Task> tasks = new ArrayList<>();
    private int totalXp = 0;

    // Components we need to use later
    private JTextField titleField;
    private JTextField daysField;
    private JCheckBox importantBox;
    private DefaultListModel<String> listModel = new DefaultListModel<>();
    private JList<String> taskList = new JList<>(listModel);
    private JLabel xpLabel;

    public TelosFrame() {
        setTitle("TELOS");
        setSize(700, 560);
        setLayout(null);                         // we place items with setBounds(x, y, w, h)
        setResizable(false);
        setLocationRelativeTo(null);             // centre of screen
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        getContentPane().setBackground(BG);

        // ---- Header ----
        JPanel header = new JPanel(null);
        header.setBackground(NAVY);
        header.setBounds(0, 0, 700, 80);
        add(header);

        JLabel logo = new JLabel("TELOS");
        logo.setFont(new Font("SansSerif", Font.BOLD, 30));
        logo.setForeground(Color.WHITE);
        logo.setBounds(30, 12, 200, 35);
        header.add(logo);

        JLabel tagline = new JLabel("Procrastinating? It's so last season!");
        tagline.setFont(new Font("SansSerif", Font.PLAIN, 13));
        tagline.setForeground(PINK);
        tagline.setBounds(30, 47, 300, 20);
        header.add(tagline);

        xpLabel = new JLabel("XP: 0");
        xpLabel.setFont(new Font("SansSerif", Font.BOLD, 22));
        xpLabel.setForeground(PINK);
        xpLabel.setHorizontalAlignment(SwingConstants.RIGHT);
        xpLabel.setBounds(450, 22, 210, 35);
        header.add(xpLabel);

        // ---- Input row ----
        JLabel titleLabel = makeLabel("Task title");
        titleLabel.setBounds(30, 100, 200, 20);
        add(titleLabel);

        titleField = new JTextField();
        titleField.setFont(new Font("SansSerif", Font.PLAIN, 15));
        titleField.setBounds(30, 122, 300, 36);
        add(titleField);

        JLabel daysLabel = makeLabel("Days");
        daysLabel.setBounds(345, 100, 100, 20);
        add(daysLabel);

        daysField = new JTextField();
        daysField.setFont(new Font("SansSerif", Font.PLAIN, 15));
        daysField.setBounds(345, 122, 70, 36);
        add(daysField);

        importantBox = new JCheckBox("Important");
        importantBox.setFont(new Font("SansSerif", Font.PLAIN, 14));
        importantBox.setForeground(NAVY);
        importantBox.setBackground(BG);
        importantBox.setBounds(425, 122, 110, 36);
        add(importantBox);

        JButton addButton = makeButton("+ Add", PINK);
        addButton.setBounds(545, 122, 125, 36);
        add(addButton);

        // ---- Task list ----
        taskList.setFont(new Font("SansSerif", Font.PLAIN, 15));
        taskList.setFixedCellHeight(32);
        taskList.setSelectionBackground(new Color(253, 226, 233));
        JScrollPane scroll = new JScrollPane(taskList);
        scroll.setBounds(30, 175, 640, 270);
        add(scroll);

        // ---- Bottom buttons ----
        JButton doneButton = makeButton("Mark as Done", NAVY);
        doneButton.setBounds(30, 460, 180, 40);
        add(doneButton);

        JButton deleteButton = makeButton("Delete", GREY);
        deleteButton.setBounds(225, 460, 120, 40);
        add(deleteButton);

        // ---- What each button does ----
        addButton.addActionListener(e -> addTask());
        doneButton.addActionListener(e -> markDone());
        deleteButton.addActionListener(e -> deleteTask());

        setVisible(true);
    }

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

    // Redraws the list and the XP label
    private void refresh() {
        listModel.clear();
        for (Task t : tasks) {
            listModel.addElement(t.toString());
        }
        xpLabel.setText("XP: " + totalXp);
    }

    // Small helpers so we don't repeat the same styling
    private JLabel makeLabel(String text) {
        JLabel label = new JLabel(text);
        label.setFont(new Font("SansSerif", Font.BOLD, 13));
        label.setForeground(NAVY);
        return label;
    }

    private JButton makeButton(String text, Color color) {
        JButton button = new JButton(text);
        button.setFont(new Font("SansSerif", Font.BOLD, 14));
        button.setBackground(color);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setOpaque(true);
        return button;
    }
}
