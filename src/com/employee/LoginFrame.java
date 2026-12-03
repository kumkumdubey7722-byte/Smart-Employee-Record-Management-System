
package com.employee;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class LoginFrame extends JFrame {

    private JTextField usernameField;
    private JPasswordField passwordField;
    private JCheckBox showPassword;

    private final UserDAO userDAO = new UserDAO();

    // PROFESSIONAL FOREST GREEN THEME

    private static final Color PRIMARY_COLOR =
            new Color(0, 127, 95);

    private static final Color ACCENT_COLOR =
            new Color(43, 147, 72);

    private static final Color DARK_GREEN =
            new Color(24, 59, 42);

    private static final Color BACKGROUND_COLOR =
            new Color(244, 248, 245);

    private static final Color LIGHT_GREEN =
            new Color(226, 242, 232);

    private static final Color BORDER_COLOR =
            new Color(204, 228, 211);

    private static final Color WHITE = Color.WHITE;

    public LoginFrame() {

        setTitle("Smart Employee Record Management System - Login");

        setSize(520, 650);

        setMinimumSize(new Dimension(480, 600));

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setLocationRelativeTo(null);

        setResizable(false);

        createLoginUI();
    }

    // LOGIN UI

    private void createLoginUI() {

        JPanel mainPanel = new JPanel(new BorderLayout());

        mainPanel.setBackground(BACKGROUND_COLOR);

        // HEADER PANEL

        JPanel headerPanel = new JPanel();

        headerPanel.setBackground(PRIMARY_COLOR);

        headerPanel.setLayout(
                new BoxLayout(headerPanel, BoxLayout.Y_AXIS)
        );

        headerPanel.setBorder(
                new EmptyBorder(24, 20, 24, 20)
        );

        JLabel titleLabel = new JLabel("SMART EMPLOYEE");

        titleLabel.setFont(
                new Font("Segoe UI", Font.BOLD, 26)
        );

        titleLabel.setForeground(WHITE);

        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel subtitleLabel = new JLabel(
                "RECORD MANAGEMENT SYSTEM"
        );

        subtitleLabel.setFont(
                new Font("Segoe UI", Font.PLAIN, 14)
        );

        subtitleLabel.setForeground(LIGHT_GREEN);

        subtitleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        headerPanel.add(titleLabel);

        headerPanel.add(Box.createVerticalStrut(7));

        headerPanel.add(subtitleLabel);

        // LOGIN FORM PANEL

        JPanel formPanel = new JPanel();

        formPanel.setBackground(WHITE);

        formPanel.setLayout(
                new BoxLayout(formPanel, BoxLayout.Y_AXIS)
        );

        formPanel.setBorder(
                new EmptyBorder(18, 55, 18, 55)
        );

        // WELCOME LABEL

        JLabel welcomeLabel = new JLabel("Welcome Back!");

        welcomeLabel.setFont(
                new Font("Segoe UI", Font.BOLD, 24)
        );

        welcomeLabel.setForeground(DARK_GREEN);

        welcomeLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel instructionLabel = new JLabel(
                "Please login to continue"
        );

        instructionLabel.setFont(
                new Font("Segoe UI", Font.PLAIN, 13)
        );

        instructionLabel.setForeground(
                new Color(110, 125, 115)
        );

        instructionLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        // USERNAME FIELD

        JLabel usernameLabel = new JLabel("Username");

        styleLabel(usernameLabel);

        usernameField = new JTextField();

        styleField(usernameField);

        // PASSWORD FIELD

        JLabel passwordLabel = new JLabel("Password");

        styleLabel(passwordLabel);

        passwordField = new JPasswordField();

        styleField(passwordField);

        // SHOW PASSWORD CHECKBOX

        showPassword = new JCheckBox("Show Password");

        showPassword.setBackground(WHITE);

        showPassword.setForeground(DARK_GREEN);

        showPassword.setFont(
                new Font("Segoe UI", Font.PLAIN, 12)
        );

        showPassword.setAlignmentX(Component.LEFT_ALIGNMENT);

        showPassword.setFocusPainted(false);

        showPassword.setBorderPainted(false);

        showPassword.addActionListener(e -> {

            if (showPassword.isSelected()) {

                passwordField.setEchoChar((char) 0);

            } else {

                passwordField.setEchoChar('\u2022');
            }
        });

        // LOGIN BUTTON

        JButton loginButton = new JButton("LOGIN");

        styleButton(loginButton);

        // CREATE ACCOUNT BUTTON

        JButton registerButton =
                new JButton("CREATE ACCOUNT");

        styleRegisterButton(registerButton);

        // BUTTON ACTIONS

        loginButton.addActionListener(
                e -> loginUser()
        );

        registerButton.addActionListener(
                e -> showRegisterDialog()
        );

        // ADD COMPONENTS TO FORM

        formPanel.add(welcomeLabel);

        formPanel.add(Box.createVerticalStrut(5));

        formPanel.add(instructionLabel);

        formPanel.add(Box.createVerticalStrut(22));

        formPanel.add(usernameLabel);

        formPanel.add(Box.createVerticalStrut(5));

        formPanel.add(usernameField);

        formPanel.add(Box.createVerticalStrut(14));

        formPanel.add(passwordLabel);

        formPanel.add(Box.createVerticalStrut(5));

        formPanel.add(passwordField);

        formPanel.add(Box.createVerticalStrut(6));

        formPanel.add(showPassword);

        formPanel.add(Box.createVerticalStrut(14));

        formPanel.add(loginButton);

        formPanel.add(Box.createVerticalStrut(10));

        formPanel.add(registerButton);

        // MAIN PANEL

        mainPanel.add(headerPanel, BorderLayout.NORTH);

        mainPanel.add(formPanel, BorderLayout.CENTER);

        add(mainPanel);
    }

    // INPUT FIELD DESIGN

    private void styleField(JTextField field) {

        field.setFont(
                new Font("Segoe UI", Font.PLAIN, 14)
        );

        field.setForeground(DARK_GREEN);

        field.setBackground(WHITE);

        field.setCaretColor(PRIMARY_COLOR);

        field.setPreferredSize(
                new Dimension(300, 40)
        );

        field.setMaximumSize(
                new Dimension(Integer.MAX_VALUE, 40)
        );

        field.setBorder(
                BorderFactory.createCompoundBorder(

                        BorderFactory.createLineBorder(
                                BORDER_COLOR
                        ),

                        new EmptyBorder(7, 10, 7, 10)
                )
        );

        field.setAlignmentX(Component.LEFT_ALIGNMENT);
    }

    // LABEL DESIGN

    private void styleLabel(JLabel label) {

        label.setFont(
                new Font("Segoe UI", Font.BOLD, 13)
        );

        label.setForeground(DARK_GREEN);

        label.setAlignmentX(Component.LEFT_ALIGNMENT);
    }

    // LOGIN BUTTON DESIGN

    private void styleButton(JButton button) {

        button.setFont(
                new Font("Segoe UI", Font.BOLD, 15)
        );

        button.setForeground(WHITE);

        button.setBackground(ACCENT_COLOR);

        button.setFocusPainted(false);

        button.setBorderPainted(false);

        button.setCursor(
                new Cursor(Cursor.HAND_CURSOR)
        );

        button.setPreferredSize(
                new Dimension(300, 42)
        );

        button.setMaximumSize(
                new Dimension(Integer.MAX_VALUE, 42)
        );

        button.setAlignmentX(Component.LEFT_ALIGNMENT);
    }

    // CREATE ACCOUNT BUTTON DESIGN

    private void styleRegisterButton(JButton button) {

        button.setFont(
                new Font("Segoe UI", Font.BOLD, 14)
        );

        button.setForeground(PRIMARY_COLOR);

        button.setBackground(LIGHT_GREEN);

        button.setFocusPainted(false);

        button.setBorderPainted(true);

        button.setBorder(
                BorderFactory.createCompoundBorder(

                        BorderFactory.createLineBorder(
                                PRIMARY_COLOR, 1
                        ),

                        new EmptyBorder(8, 10, 8, 10)
                )
        );

        button.setCursor(
                new Cursor(Cursor.HAND_CURSOR)
        );

        button.setPreferredSize(
                new Dimension(300, 42)
        );

        button.setMaximumSize(
                new Dimension(Integer.MAX_VALUE, 42)
        );

        button.setAlignmentX(Component.LEFT_ALIGNMENT);
    }

    // LOGIN OPERATION

    private void loginUser() {

        String username = usernameField.getText().trim();

        String password =
                new String(passwordField.getPassword());

        if (username.isEmpty() || password.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please enter username and password.",
                    "Validation",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        User user = userDAO.authenticateUser(
                username,
                password
        );

        if (user != null) {

            JOptionPane.showMessageDialog(
                    this,
                    "Welcome, " + user.getFullName() + "!",
                    "Login Successful",
                    JOptionPane.INFORMATION_MESSAGE
            );

            SwingUtilities.invokeLater(() -> {

                EmployeeManagementFrame dashboard =
                        new EmployeeManagementFrame();

                dashboard.setVisible(true);
            });

            dispose();

        } else {

            JOptionPane.showMessageDialog(
                    this,
                    "Invalid username or password.",
                    "Login Failed",
                    JOptionPane.ERROR_MESSAGE
            );

            passwordField.setText("");
        }
    }

    // ACCOUNT REGISTRATION DIALOG

    private void showRegisterDialog() {

        JTextField fullNameField = new JTextField();

        JTextField newUsernameField = new JTextField();

        JTextField emailField = new JTextField();

        JPasswordField newPasswordField =
                new JPasswordField();

        JPanel panel = new JPanel(
                new GridLayout(8, 1, 5, 5)
        );

        panel.setBackground(BACKGROUND_COLOR);

        panel.setBorder(
                new EmptyBorder(10, 10, 10, 10)
        );

        JLabel fullNameLabel = new JLabel("Full Name");

        JLabel usernameLabel = new JLabel("Username");

        JLabel emailLabel = new JLabel("Email");

        JLabel passwordLabel = new JLabel("Password");

        styleLabel(fullNameLabel);

        styleLabel(usernameLabel);

        styleLabel(emailLabel);

        styleLabel(passwordLabel);

        styleField(fullNameField);

        styleField(newUsernameField);

        styleField(emailField);

        styleField(newPasswordField);

        panel.add(fullNameLabel);

        panel.add(fullNameField);

        panel.add(usernameLabel);

        panel.add(newUsernameField);

        panel.add(emailLabel);

        panel.add(emailField);

        panel.add(passwordLabel);

        panel.add(newPasswordField);

        int result = JOptionPane.showConfirmDialog(
                this,
                panel,
                "Create New Account",
                JOptionPane.OK_CANCEL_OPTION,
                JOptionPane.PLAIN_MESSAGE
        );

        if (result != JOptionPane.OK_OPTION) {

            return;
        }

        String fullName = fullNameField.getText().trim();

        String username = newUsernameField.getText().trim();

        String email = emailField.getText().trim();

        String password =
                new String(newPasswordField.getPassword());

        // EMPTY FIELD VALIDATION

        if (fullName.isEmpty()
                || username.isEmpty()
                || email.isEmpty()
                || password.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please fill in all fields.",
                    "Validation",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        // EMAIL VALIDATION

        if (!email.matches(
                "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$"
        )) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please enter a valid email address.",
                    "Validation",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        // PASSWORD VALIDATION

        if (password.length() < 8) {

            JOptionPane.showMessageDialog(
                    this,
                    "Password must contain at least 8 characters.",
                    "Validation",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        // REGISTER USER

        boolean registered = userDAO.registerUser(
                username,
                email,
                password,
                fullName
        );

        if (registered) {

            JOptionPane.showMessageDialog(
                    this,
                    "Account created successfully! You can now login.",
                    "Registration Successful",
                    JOptionPane.INFORMATION_MESSAGE
            );

            usernameField.setText(username);

            passwordField.setText("");

        } else {

            JOptionPane.showMessageDialog(
                    this,
                    "Account creation failed. Username or email may already exist. Check the terminal for database errors.",
                    "Registration Failed",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    // APPLICATION MAIN METHOD

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            LoginFrame login = new LoginFrame();

            login.setVisible(true);
        });
    }
}
