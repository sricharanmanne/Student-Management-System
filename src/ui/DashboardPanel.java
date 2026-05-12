package ui;

import database.StudentDAO;

import javax.swing.*;
import java.awt.*;

public class DashboardPanel extends JPanel {

    public DashboardPanel() {

        setLayout(null);

        setBackground(new Color(35, 35, 35));

        // TITLE
        JLabel title =
                new JLabel("Dashboard Analytics");

        title.setForeground(Color.WHITE);

        title.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        30
                )
        );

        title.setBounds(40, 30, 400, 40);

        add(title);

        // TOTAL STUDENTS CARD
        JPanel totalCard = createCard(
                "Total Students",
                String.valueOf(
                        StudentDAO.getTotalStudents()
                ),
                new Color(0, 120, 215)
        );

        totalCard.setBounds(40, 120, 220, 140);

        add(totalCard);

        // TOPPER CARD
        JPanel topperCard = createCard(
                "Topper Marks",
                String.valueOf(
                        StudentDAO.getTopperMarks()
                ),
                new Color(0, 153, 76)
        );

        topperCard.setBounds(300, 120, 220, 140);

        add(topperCard);

        // AVERAGE CARD
        JPanel avgCard = createCard(
                "Average Marks",
                String.valueOf(
                        StudentDAO.getAverageMarks()
                ),
                new Color(255, 140, 0)
        );

        avgCard.setBounds(560, 120, 220, 140);

        add(avgCard);

        // DEPARTMENTS CARD
        JPanel deptCard = createCard(
                "Departments",
                String.valueOf(
                        StudentDAO.getDepartmentCount()
                ),
                new Color(180, 50, 50)
        );

        deptCard.setBounds(820, 120, 220, 140);

        add(deptCard);
    }

    // CARD CREATOR METHOD
    private JPanel createCard(
            String title,
            String value,
            Color color
    ) {

        JPanel card = new JPanel();

        card.setLayout(null);

        card.setBackground(color);

        JLabel titleLabel =
                new JLabel(title);

        titleLabel.setForeground(Color.WHITE);

        titleLabel.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        18
                )
        );

        titleLabel.setBounds(20, 20, 180, 30);

        card.add(titleLabel);

        JLabel valueLabel =
                new JLabel(value);

        valueLabel.setForeground(Color.WHITE);

        valueLabel.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        40
                )
        );

        valueLabel.setBounds(20, 60, 150, 50);

        card.add(valueLabel);

        return card;
    }
}
