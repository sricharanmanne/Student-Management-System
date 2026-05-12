package ui;

import javax.swing.*;
import java.awt.*;
import com.formdev.flatlaf.FlatDarkLaf;

public class MainDashboard extends JFrame {

    CardLayout cardLayout;

    JPanel mainPanel;

    public MainDashboard() {

        setTitle("Student Management System");

        setSize(1200, 800);

        setLocationRelativeTo(null);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setLayout(null);

        getContentPane().setBackground(
                new Color(30, 30, 30)
        );

        // ================= SIDEBAR =================

        JPanel sidebar = new JPanel();

        sidebar.setLayout(null);

        sidebar.setBackground(
                new Color(20, 20, 20)
        );

        sidebar.setBounds(0, 0, 250, 800);

        add(sidebar);

        JLabel title =
                new JLabel("ADMIN PANEL");

        title.setForeground(Color.WHITE);

        title.setFont(
                new Font("Arial", Font.BOLD, 24)
        );

        title.setBounds(30, 40, 200, 40);

        sidebar.add(title);

        // ================= BUTTONS =================

        JButton dashboardBtn =
                new JButton("Dashboard");

        dashboardBtn.setBounds(30, 140, 180, 45);

        sidebar.add(dashboardBtn);

        JButton addStudentBtn =
                new JButton("Add Student");

        addStudentBtn.setBounds(30, 220, 180, 45);

        sidebar.add(addStudentBtn);

        JButton viewStudentsBtn =
                new JButton("View Students");

        viewStudentsBtn.setBounds(30, 300, 180, 45);

        sidebar.add(viewStudentsBtn);

        JButton logoutBtn =
                new JButton("Logout");

        logoutBtn.setBounds(30, 380, 180, 45);

        logoutBtn.setBackground(
                new Color(150, 40, 40)
        );

        logoutBtn.setForeground(Color.WHITE);

        sidebar.add(logoutBtn);

        // ================= MAIN PANEL =================

        cardLayout = new CardLayout();

        mainPanel = new JPanel(cardLayout);

        mainPanel.setBounds(250, 0, 950, 800);

        add(mainPanel);

        // ================= PANELS =================

        DashboardPanel dashboardPanel =
                new DashboardPanel();

        AddStudentPanel addStudentPanel =
                new AddStudentPanel();

        ViewStudentsPanel viewStudentsPanel =
                new ViewStudentsPanel();

        // ADD PANELS TO CARDLAYOUT

        mainPanel.add(
                dashboardPanel,
                "dashboard"
        );

        mainPanel.add(
                addStudentPanel,
                "addStudent"
        );

        mainPanel.add(
                viewStudentsPanel,
                "viewStudents"
        );

        // ================= BUTTON ACTIONS =================

        dashboardBtn.addActionListener(e -> {

            cardLayout.show(
                    mainPanel,
                    "dashboard"
            );

        });

        addStudentBtn.addActionListener(e -> {

            cardLayout.show(
                    mainPanel,
                    "addStudent"
            );

        });

        viewStudentsBtn.addActionListener(e -> {

            cardLayout.show(
                    mainPanel,
                    "viewStudents"
            );

        });

        logoutBtn.addActionListener(e -> {

            int choice =
                    JOptionPane.showConfirmDialog(
                            null,
                            "Do You Want To Logout?",
                            "Logout",
                            JOptionPane.YES_NO_OPTION
                    );

            if(choice == JOptionPane.YES_OPTION) {

                dispose();

                new LoginPage();
            }

        });

        setVisible(true);
    }

    public static void main(String[] args) {

        try {

            UIManager.setLookAndFeel(
                    new FlatDarkLaf()
            );

        } catch (Exception e) {

            e.printStackTrace();
        }

        new MainDashboard();
    }
}
