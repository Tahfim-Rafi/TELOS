
package telos.view;

import telos.dao.TaskDAO;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.sql.SQLException;
import java.time.*;
import java.time.format.DateTimeParseException;
import java.util.List;

class MyTasksPanel extends JPanel {

    private final Color PINK = new Color(241, 85, 122);
    private final Color DARK = new Color(30, 27, 55);
    private final Color MUTED = new Color(130, 126, 145);
    private final Color BG = new Color(250, 248, 255);
    private final Color ROW = new Color(240, 238, 235);
    private final Color GREEN_BG = new Color(221, 243, 229);
    private final Color GREEN = new Color(32, 159, 89);

    private final int userId;
    private final TaskDAO taskDAO = new TaskDAO();

    private JPanel taskList;
    private JLabel countLabel;

    public MyTasksPanel(int userId) {

        this.userId = userId;

        setLayout(new BorderLayout());
        setBackground(BG);
        setBorder(new EmptyBorder(25, 30, 25, 30));

        // HEADER
        JPanel header = new JPanel(new BorderLayout());
        header.setOpaque(false);
        header.setBorder(new EmptyBorder(0, 0, 22, 0));

        JLabel heading = new JLabel("My Tasks");
        heading.setFont(new Font("SansSerif", Font.BOLD, 28));
        heading.setForeground(DARK);

        countLabel = new JLabel();
        countLabel.setFont(new Font("SansSerif", Font.PLAIN, 13));
        countLabel.setForeground(MUTED);

        header.add(heading, BorderLayout.WEST);
        header.add(countLabel, BorderLayout.EAST);

        add(header, BorderLayout.NORTH);

        // TASK LIST
        taskList = new JPanel();
        taskList.setLayout(new BoxLayout(taskList, BoxLayout.Y_AXIS));
        taskList.setBackground(BG);

        JScrollPane scrollPane = new JScrollPane(taskList);
        scrollPane.setBorder(null);
        scrollPane.setBackground(BG);
        scrollPane.getViewport().setBackground(BG);
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);
        scrollPane.setHorizontalScrollBarPolicy(
                JScrollPane.HORIZONTAL_SCROLLBAR_NEVER
        );

        add(scrollPane, BorderLayout.CENTER);

        loadTasks();
    }

    // LOAD TASKS FROM DATABASE
    public void loadTasks() {

        taskList.removeAll();

        List<String[]> tasks = taskDAO.getUserTasks(userId);

        int completed = 0;

        for (String[] task : tasks) {

            if (task[5].equalsIgnoreCase("completed")) {
                completed++;
            }

            taskList.add(createTaskCard(task));
            taskList.add(Box.createVerticalStrut(12));
        }

        countLabel.setText(
                completed + " of " + tasks.size() + " completed"
        );

        if (tasks.isEmpty()) {

            JLabel empty = new JLabel(
                    "<html><center>No tasks yet.<br>"
                            + "Click New Task to get started!</center></html>"
            );

            empty.setFont(new Font("SansSerif", Font.PLAIN, 16));
            empty.setForeground(MUTED);
            empty.setAlignmentX(Component.CENTER_ALIGNMENT);

            taskList.add(Box.createVerticalStrut(70));
            taskList.add(empty);
        }

        taskList.revalidate();
        taskList.repaint();
    }

    // CREATE ONE TASK ROW
    private JPanel createTaskCard(String[] task) {

        int taskId = Integer.parseInt(task[0]);
        String title = task[1];
        int durationDays = Integer.parseInt(task[3]);
        String createdAt = task[4];
        String status = task[5];
        int xpReward = Integer.parseInt(task[6]);

        boolean isCompleted = status.equalsIgnoreCase("completed");

        RoundedPanel card = new RoundedPanel(ROW);
        card.setLayout(new BorderLayout(15, 0));
        card.setBorder(new EmptyBorder(12, 15, 12, 15));
        card.setAlignmentX(Component.LEFT_ALIGNMENT);
        card.setMaximumSize(new Dimension(Integer.MAX_VALUE, 94));
        card.setPreferredSize(new Dimension(700, 94));

        // COMPLETION BUTTON
        JButton checkButton = new JButton() {

            @Override
            protected void paintComponent(Graphics g) {

                Graphics2D g2 = (Graphics2D) g.create();

                g2.setRenderingHint(
                        RenderingHints.KEY_ANTIALIASING,
                        RenderingHints.VALUE_ANTIALIAS_ON
                );

                int size = Math.min(getWidth(), getHeight()) - 6;
                int x = (getWidth() - size) / 2;
                int y = (getHeight() - size) / 2;

                if (isCompleted) {

                    // Completed: solid pink button
                    g2.setColor(PINK);
                    g2.fillRoundRect(x, y, size, size, 14, 14);

                    // White checkmark
                    g2.setColor(Color.WHITE);
                    g2.setStroke(new BasicStroke(
                            3.5f,
                            BasicStroke.CAP_ROUND,
                            BasicStroke.JOIN_ROUND
                    ));

                    g2.drawLine(
                            x + 11, y + size / 2,
                            x + size / 2 - 2, y + size - 13
                    );

                    g2.drawLine(
                            x + size / 2 - 2, y + size - 13,
                            x + size - 10, y + 12
                    );

                } else {

                    // Pending: white button with thick pink outline
                    g2.setColor(Color.WHITE);
                    g2.fillRoundRect(x, y, size, size, 14, 14);

                    g2.setColor(PINK);
                    g2.setStroke(new BasicStroke(3f));
                    g2.drawRoundRect(x, y, size, size, 14, 14);
                }

                g2.dispose();
            }
        };

        checkButton.setPreferredSize(new Dimension(48, 48));
        checkButton.setMinimumSize(new Dimension(48, 48));
        checkButton.setMaximumSize(new Dimension(48, 48));
        checkButton.setOpaque(false);
        checkButton.setContentAreaFilled(false);
        checkButton.setBorderPainted(false);
        checkButton.setFocusPainted(false);
        checkButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        checkButton.setToolTipText(
                isCompleted ? "Task completed" : "Mark task as completed"
        );
        checkButton.setEnabled(!isCompleted);

        checkButton.addActionListener(e -> {

            int choice = JOptionPane.showConfirmDialog(
                    this,
                    "Complete \"" + title + "\" and earn "
                            + xpReward + " XP?",
                    "Complete Task",
                    JOptionPane.YES_NO_OPTION
            );

            if (choice == JOptionPane.YES_OPTION) {

                try {
                    taskDAO.completeTask(taskId, userId);
                    loadTasks();

                    JOptionPane.showMessageDialog(
                            this,
                            "+" + xpReward + " XP earned!",
                            "Task Completed",
                            JOptionPane.INFORMATION_MESSAGE
                    );

                } catch (SQLException ex) {
                    ex.printStackTrace();

                    JOptionPane.showMessageDialog(
                            this,
                            "Could not complete task. Please try again."
                    );
                }
            }
        });

        // TASK INFORMATION
        JPanel info = new JPanel();
        info.setLayout(new BoxLayout(info, BoxLayout.Y_AXIS));
        info.setOpaque(false);

        JLabel taskTitle = new JLabel(title);
        taskTitle.setFont(new Font("SansSerif", Font.BOLD, 17));
        taskTitle.setForeground(isCompleted ? MUTED : DARK);

        String dateInfo = getCreatedAgo(createdAt)
                + "  ·  " + getDueText(createdAt, durationDays);

        JLabel dateLabel = new JLabel(dateInfo);
        dateLabel.setFont(new Font("SansSerif", Font.PLAIN, 13));
        dateLabel.setForeground(MUTED);

        info.add(taskTitle);
        info.add(Box.createVerticalStrut(6));
        info.add(dateLabel);

        // XP BADGE
        JLabel xpBadge = new JLabel("+" + xpReward + " XP");
        xpBadge.setFont(new Font("SansSerif", Font.BOLD, 13));
        xpBadge.setForeground(GREEN);
        xpBadge.setOpaque(true);
        xpBadge.setBackground(GREEN_BG);
        xpBadge.setBorder(new EmptyBorder(12, 20, 12, 20));

        JPanel xpWrapper = new JPanel(new GridBagLayout());
        xpWrapper.setOpaque(false);
        xpWrapper.add(xpBadge);

        card.add(checkButton, BorderLayout.WEST);
        card.add(info, BorderLayout.CENTER);
        card.add(xpWrapper, BorderLayout.EAST);

        return card;
    }

    // CREATED TIME
    private String getCreatedAgo(String createdAt) {

        try {
            Instant created = LocalDateTime.parse(
                    createdAt.replace(" ", "T")
            ).toInstant(ZoneOffset.UTC);

            Duration elapsed = Duration.between(created, Instant.now());

            long minutes = elapsed.toMinutes();
            long hours = elapsed.toHours();
            long days = elapsed.toDays();

            if (minutes < 1) return "Created just now";
            if (minutes < 60) return "Created " + minutes + " min ago";
            if (hours < 24) return "Created " + hours + " hr ago";
            if (days == 1) return "Created yesterday";

            return "Created " + days + " days ago";

        } catch (DateTimeParseException e) {
            return "Recently created";
        }
    }

    // DUE DATE
    private String getDueText(String createdAt, int durationDays) {

        try {
            LocalDateTime created = LocalDateTime.parse(
                    createdAt.replace(" ", "T")
            );

            LocalDate dueDate = created.toLocalDate()
                    .plusDays(durationDays);

            LocalDate today = LocalDate.now(ZoneOffset.UTC);

            long daysLeft = java.time.temporal.ChronoUnit.DAYS.between(
                    today, dueDate
            );

            if (daysLeft < 0) {
                return "Overdue";
            } else if (daysLeft == 0) {
                return "Due today";
            } else if (daysLeft == 1) {
                return "Due tomorrow";
            } else {
                return "Due in " + daysLeft + " days";
            }

        } catch (DateTimeParseException e) {
            return "Due in " + durationDays + " days";
        }
    }

    // ROUNDED TASK CARD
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
}
