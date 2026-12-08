package telos.view;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class RegisterFrame extends JPanel {

    private final Color INPUT;
    private final Color PINK;
    private final Color WHITE;
    private final Color MUTED;
    private final Color BORDER;

    private JTextField fullName;
    private JTextField username;
    private JTextField email;
    private JPasswordField password;
    private JPasswordField confirmPassword;

    private JLabel message;

    private final Runnable onLogin;

    public RegisterFrame(
            Color bg,
            Color card,
            Color input,
            Color pink,
            Color white,
            Color muted,
            Color border,
            Runnable onLogin
    ) {
        this.INPUT = input;
        this.PINK = pink;
        this.WHITE = white;
        this.MUTED = muted;
        this.BORDER = border;
        this.onLogin = onLogin;

        setOpaque(false);
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));

        createForm();
    }

    private void createForm() {
        JLabel title = createLabel("Create your account", 21, WHITE, true);
        JLabel subtitle = createLabel(
                "A fresh start to getting things done.", 12, MUTED, false);

        fullName = createTextField("Full name");
        username = createTextField("Username");
        email = createTextField("Email address");
        password = createPasswordField();
        confirmPassword = createPasswordField();

        message = createLabel(" ", 11, PINK, false);

        // Rows: [name | username]  [email]  [password | confirm]
        JPanel nameRow = createRow(
                createFieldGroup("Full name", fullName),
                createFieldGroup("Username", username));

        JPanel emailRow = createRow(
                createFieldGroup("Email address", email));

        JPanel passwordRow = createRow(
                createFieldGroup("Password", password),
                createFieldGroup("Confirm password", confirmPassword));

        JButton registerButton = createMainButton("Create account");
        registerButton.addActionListener(e -> register());

        JLabel bottom = createLabel(
                "Already have an account? Login", 12, PINK, true);
        bottom.setCursor(new Cursor(Cursor.HAND_CURSOR));
        bottom.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent e) {
                onLogin.run();
            }
        });

        add(title);
        add(Box.createVerticalStrut(4));
        add(subtitle);
        add(Box.createVerticalStrut(20));

        add(nameRow);
        add(Box.createVerticalStrut(14));
        add(emailRow);
        add(Box.createVerticalStrut(14));
        add(passwordRow);

        add(Box.createVerticalStrut(10));
        add(message);
        add(Box.createVerticalStrut(10));

        add(registerButton);
        add(Box.createVerticalStrut(14));
        add(bottom);
    }

    // One row of equally wide field groups, stretched to full width
    private JPanel createRow(JComponent... groups) {
        JPanel row = new JPanel(new GridLayout(1, groups.length, 12, 0));
        row.setOpaque(false);
        row.setAlignmentX(Component.LEFT_ALIGNMENT);

        for (JComponent group : groups) {
            row.add(group);
        }

        row.setMaximumSize(new Dimension(
                Integer.MAX_VALUE, row.getPreferredSize().height));
        return row;
    }

    // Label on top, input underneath, both flush left
    private JPanel createFieldGroup(String labelText, JComponent field) {
        JPanel group = new JPanel();
        group.setOpaque(false);
        group.setLayout(new BoxLayout(group, BoxLayout.Y_AXIS));

        JLabel label = createLabel(labelText, 12, WHITE, true);
        label.setAlignmentX(Component.LEFT_ALIGNMENT);
        field.setAlignmentX(Component.LEFT_ALIGNMENT);

        group.add(label);
        group.add(Box.createVerticalStrut(6));
        group.add(field);

        return group;
    }

    private JTextField createTextField(String placeholder) {
        JTextField field = new JTextField();

        styleInput(field);
        field.setText(placeholder);
        field.setForeground(MUTED);

        field.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent e) {
                if (field.getText().equals(placeholder)) {
                    field.setText("");
                    field.setForeground(WHITE);
                }
            }

            public void focusLost(java.awt.event.FocusEvent e) {
                if (field.getText().isEmpty()) {
                    field.setText(placeholder);
                    field.setForeground(MUTED);
                }
            }
        });

        return field;
    }

    private JPasswordField createPasswordField() {
        JPasswordField field = new JPasswordField();
        styleInput(field);
        return field;
    }

    private void styleInput(JTextField field) {
        field.setBackground(INPUT);
        field.setForeground(WHITE);
        field.setCaretColor(PINK);
        field.setFont(new Font("SansSerif", Font.PLAIN, 13));

        field.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDER, 1),
                new EmptyBorder(0, 12, 0, 12)
        ));

        field.setAlignmentX(Component.LEFT_ALIGNMENT);
        field.setPreferredSize(new Dimension(100, 40));
        field.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));
    }

    private JLabel createLabel(
            String text, int size, Color color, boolean bold
    ) {
        JLabel label = new JLabel(text);
        label.setFont(new Font(
                "SansSerif",
                bold ? Font.BOLD : Font.PLAIN,
                size
        ));
        label.setForeground(color);
        label.setAlignmentX(Component.LEFT_ALIGNMENT);
        return label;
    }

    private JButton createMainButton(String text) {
        JButton button = new JButton(text);

        button.setBackground(PINK);
        button.setForeground(WHITE);
        button.setFont(new Font("SansSerif", Font.BOLD, 14));
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));

        button.setPreferredSize(new Dimension(100, 43));
        button.setMaximumSize(new Dimension(Integer.MAX_VALUE, 43));
        button.setAlignmentX(Component.LEFT_ALIGNMENT);

        return button;
    }

    // REGISTRATION VALIDATION
    private void register() {
        String name = getText(fullName, "Full name");
        String user = getText(username, "Username");
        String userEmail = getText(email, "Email address");

        String pass = new String(password.getPassword());
        String confirm = new String(confirmPassword.getPassword());

        if (name.isEmpty() || user.isEmpty() || userEmail.isEmpty()
                || pass.isEmpty() || confirm.isEmpty()) {
            message.setText("Please fill in all fields.");
            return;
        }

        if (!userEmail.contains("@") || !userEmail.contains(".")) {
            message.setText("Please enter a valid email address.");
            return;
        }

        if (pass.length() < 6) {
            message.setText("Password must be at least 6 characters.");
            return;
        }

        if (!pass.equals(confirm)) {
            message.setText("Passwords do not match.");
            return;
        }

        message.setText("Details validated! Ready to create your account.");
    }

    private String getText(JTextField field, String placeholder) {
        String value = field.getText().trim();

        if (value.equals(placeholder)) {
            return "";
        }

        return value;
    }
}