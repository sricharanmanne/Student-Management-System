package ui;

import javax.swing.*;
import java.awt.*;

public class LoginPage extends JFrame {

    public LoginPage() {

        setTitle(
                "Student Management System - Login"
        );

        getContentPane().setBackground(
                new Color(30, 30, 30)
        );

        setLayout(null);

        // HEADING
        JLabel heading =
                new JLabel("ADMIN LOGIN");

        heading.setForeground(Color.WHITE);

        heading.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        28
                )
        );

        heading.setBounds(140, 40, 300, 40);

        add(heading);

        // USERNAME LABEL
        JLabel userLabel =
                new JLabel("Username");

        userLabel.setForeground(Color.WHITE);

        userLabel.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        18
                )
        );

        userLabel.setBounds(60, 130, 120, 30);

        add(userLabel);

        // USERNAME FIELD
        JTextField userField =
                new JTextField();

        userField.setBounds(180, 130, 200, 35);

        userField.setFont(
                new Font(
                        "Arial",
                        Font.PLAIN,
                        16
                )
        );

        add(userField);

        // PASSWORD LABEL
        JLabel passLabel =
                new JLabel("Password");

        passLabel.setForeground(Color.WHITE);

        passLabel.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        18
                )
        );

        passLabel.setBounds(60, 200, 120, 30);

        add(passLabel);

        // PASSWORD FIELD
        JPasswordField passField =
                new JPasswordField();

        passField.setBounds(180, 200, 200, 35);

        passField.setFont(
                new Font(
                        "Arial",
                        Font.PLAIN,
                        16
                )
        );

        add(passField);

        // SHOW PASSWORD CHECKBOX
        JCheckBox showPassword =
                new JCheckBox("Show Password");

        showPassword.setBounds(
                180,
                240,
                150,
                25
        );

        showPassword.setBackground(
                new Color(30, 30, 30)
        );

        showPassword.setForeground(
                Color.WHITE
        );

        showPassword.setFocusPainted(false);

        add(showPassword);

        // SHOW PASSWORD ACTION
        showPassword.addActionListener(e -> {

            if(showPassword.isSelected()) {

                passField.setEchoChar(
                        (char) 0
                );

            } else {

                passField.setEchoChar('•');
            }
        });

        // LOGIN BUTTON
        JButton loginBtn =
                new JButton("Login");

        loginBtn.setBounds(
                180,
                290,
                200,
                40
        );

        loginBtn.setBackground(
                new Color(0, 120, 215)
        );

        loginBtn.setForeground(
                Color.WHITE
        );

        loginBtn.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        18
                )
        );

        loginBtn.setFocusPainted(false);

        loginBtn.setBorderPainted(false);

        loginBtn.setCursor(
                new Cursor(Cursor.HAND_CURSOR)
        );

        add(loginBtn);

        // ENTER KEY SUPPORT
        getRootPane().setDefaultButton(
                loginBtn
        );

        // LOGIN ACTION
        loginBtn.addActionListener(e -> {

            String username =
                    userField.getText();

            String password =
                    new String(
                            passField.getPassword()
                    );

            if(username.equals("admin")
                    &&
                    password.equals("admin123")) {

                JOptionPane.showMessageDialog(
                        null,
                        "Login Successful!"
                );

                new MainDashboard();

                dispose();

            } else {

                JOptionPane.showMessageDialog(
                        null,
                        "Invalid Username or Password!"
                );
            }
        });

        setSize(500, 450);

        setLocationRelativeTo(null);

        setDefaultCloseOperation(
                JFrame.EXIT_ON_CLOSE
        );

        setVisible(true);
    }
}
