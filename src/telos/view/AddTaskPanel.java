
package telos.view;

import telos.dao.TaskDAO;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.sql.SQLException;

public class AddTaskPanel extends JPanel {

    private final Color PINK = new Color(241, 85, 122);
    private final Color DARK = new Color(30, 27, 55);
    private final Color MUTED = new Color(112, 105, 145);
    private final Color INPUT = new Color(243, 240, 252);
    private final Color BORDER = new Color(220, 215, 235);

    private final TaskDAO taskDAO = new TaskDAO();
    private final int userId;

    private JTextField titleField;
    private JTextArea descriptionArea;
    private JSpinner durationSpinner;
    private JLabel message;

    public AddTaskPanel(int userId, Runnable onTaskAdded, Runnable onCancel) {

        this.userId = userId;

        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        setBackground(Color.WHITE);
        setBorder(new EmptyBorder(25, 30, 25, 30));

        JLabel heading = createLabel("Create a new task", 22, true);
        JLabel subtitle = createLabel(
                "Break your procrastination. One task at a time.",
                12, false
        );

        titleField = new JTextField();
        styleInput(titleField);

        descriptionArea = new JTextArea(4, 20);
        descriptionArea.setFont(new Font("SansSerif", Font.PLAIN, 13));
        descriptionArea.setLineWrap(true);
        descriptionArea.setWrapStyleWord(true);
        descriptionArea.setBackground(INPUT);
        descriptionArea.setForeground(DARK);
        descriptionArea.setBorder(new EmptyBorder(10, 12, 10, 12));

        JScrollPane descriptionScroll = new JScrollPane(descriptionArea);
        descriptionScroll.setBorder(BorderFactory.createLineBorder(BORDER));
        descriptionScroll.setAlignmentX(Component.LEFT_ALIGNMENT);
        descriptionScroll.setMaximumSize(new Dimension(Integer.MAX_VALUE, 110));

        durationSpinner = new JSpinner(
                new SpinnerNumberModel(1, 1, 365, 1)
        );
        durationSpinner.setFont(new Font("SansSerif", Font.PLAIN, 13));
        durationSpinner.setMaximumSize(new Dimension(150, 40));
        durationSpinner.setAlignmentX(Component.LEFT_ALIGNMENT);

        message = createLabel(" ", 12, false);
        message.setForeground(PINK);

        JButton addButton = new JButton("Add Task");
        styleButton(addButton);

        JButton cancelButton = new JButton("Cancel");
        cancelButton.setFont(new Font("SansSerif", Font.BOLD, 13));
        cancelButton.setForeground(MUTED);
        cancelButton.setFocusPainted(false);

        addButton.addActionListener(e -> {

            String title = titleField.getText().trim();
            String description = descriptionArea.getText().trim();
            int durationDays = (int) durationSpinner.getValue();

            if (title.isEmpty()) {
                message.setText("Please enter a task title.");
                return;
            }

            try {
                taskDAO.insertTask(
                        userId, title, description, durationDays
                );

                JOptionPane.showMessageDialog(
                        this,
                        "Task added successfully!",
                        "Success",
                        JOptionPane.INFORMATION_MESSAGE
                );

                onTaskAdded.run();

            } catch (SQLException ex) {
                message.setText("Could not save task. Please try again.");
                ex.printStackTrace();
            }
        });

        cancelButton.addActionListener(e -> onCancel.run());

        add(heading);
        add(Box.createVerticalStrut(6));
        add(subtitle);
        add(Box.createVerticalStrut(25));

        add(createLabel("Task title", 13, true));
        add(Box.createVerticalStrut(7));
        add(titleField);
        add(Box.createVerticalStrut(18));

        add(createLabel("Description", 13, true));
        add(Box.createVerticalStrut(7));
        add(descriptionScroll);
        add(Box.createVerticalStrut(18));

        add(createLabel("Expected duration (days)", 13, true));
        add(Box.createVerticalStrut(7));
        add(durationSpinner);
        add(Box.createVerticalStrut(12));

        add(message);
        add(Box.createVerticalStrut(15));

        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        buttons.setOpaque(false);
        buttons.setAlignmentX(Component.LEFT_ALIGNMENT);
        buttons.add(addButton);
        buttons.add(cancelButton);
        add(buttons);
    }

    private JLabel createLabel(String text, int size, boolean bold) {
        JLabel label = new JLabel(text);
        label.setFont(new Font("SansSerif",
                bold ? Font.BOLD : Font.PLAIN, size));
        label.setForeground(DARK);
        label.setAlignmentX(Component.LEFT_ALIGNMENT);
        return label;
    }

    private void styleInput(JTextField field) {
        field.setFont(new Font("SansSerif", Font.PLAIN, 13));
        field.setBackground(INPUT);
        field.setForeground(DARK);
        field.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDER),
                new EmptyBorder(10, 12, 10, 12)
        ));
        field.setPreferredSize(new Dimension(300, 42));
        field.setMaximumSize(new Dimension(Integer.MAX_VALUE, 42));
        field.setAlignmentX(Component.LEFT_ALIGNMENT);
    }

    private void styleButton(JButton button) {
        button.setBackground(PINK);
        button.setForeground(Color.WHITE);
        button.setFont(new Font("SansSerif", Font.BOLD, 13));
        button.setFocusPainted(false);
        button.setBorder(new EmptyBorder(12, 22, 12, 22));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }
}
