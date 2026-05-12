package ui;

import model.Student;
import database.StudentDAO;
import javax.swing.*;
import java.awt.*;

public class AddStudentPanel extends JPanel {

    public AddStudentPanel() {

        setLayout(null);

        setBackground(new Color(40, 40, 40));

        JLabel title =
                new JLabel("Add Student");

        title.setForeground(Color.WHITE);

        title.setFont(
                new Font("Arial", Font.BOLD, 28)
        );

        title.setBounds(40, 30, 300, 40);

        add(title);

        // ID
        JLabel idLabel =
                new JLabel("Student ID");

        idLabel.setForeground(Color.WHITE);

        idLabel.setFont(
                new Font("Arial", Font.BOLD, 18)
        );

        idLabel.setBounds(80, 120, 150, 30);

        add(idLabel);

        JTextField idField =
                new JTextField();

        idField.setBounds(280, 120, 250, 35);

        add(idField);

        // NAME
        JLabel nameLabel =
                new JLabel("Student Name");

        nameLabel.setForeground(Color.WHITE);

        nameLabel.setFont(
                new Font("Arial", Font.BOLD, 18)
        );

        nameLabel.setBounds(80, 180, 150, 30);

        add(nameLabel);

        JTextField nameField =
                new JTextField();

        nameField.setBounds(280, 180, 250, 35);

        add(nameField);

        // DEPARTMENT
        JLabel deptLabel =
                new JLabel("Department");

        deptLabel.setForeground(Color.WHITE);

        deptLabel.setFont(
                new Font("Arial", Font.BOLD, 18)
        );

        deptLabel.setBounds(80, 240, 150, 30);

        add(deptLabel);

        JTextField deptField =
                new JTextField();

        deptField.setBounds(280, 240, 250, 35);

        add(deptField);

        // MARKS
        JLabel marksLabel =
                new JLabel("Marks");

        marksLabel.setForeground(Color.WHITE);

        marksLabel.setFont(
                new Font("Arial", Font.BOLD, 18)
        );

        marksLabel.setBounds(80, 300, 150, 30);

        add(marksLabel);

        JTextField marksField =
                new JTextField();

        marksField.setBounds(280, 300, 250, 35);

        add(marksField);

        // BUTTON
        JButton saveBtn =
                new JButton("Add Student");

        saveBtn.setBounds(280, 380, 200, 45);

        saveBtn.setBackground(
                new Color(0, 120, 215)
        );

        saveBtn.setForeground(Color.WHITE);

        saveBtn.setFont(
                new Font("Arial", Font.BOLD, 16)
        );

        add(saveBtn);

        // ACTION
        saveBtn.addActionListener(e -> {

            String id = idField.getText();

            String name = nameField.getText();

            String dept = deptField.getText();

            String marks = marksField.getText();

            if(id.isEmpty() ||
                    name.isEmpty() ||
                    dept.isEmpty() ||
                    marks.isEmpty()) {

                JOptionPane.showMessageDialog(
                        null,
                        "Please Fill All Fields!"
                );

                return;
            }

            Student student =
                    new Student(
                            id,
                            name,
                            dept,
                            marks
                    );

            StudentDAO.addStudent(student);

            JOptionPane.showMessageDialog(
                    null,
                    "Student Added Successfully!"
            );

            idField.setText("");

            nameField.setText("");

            deptField.setText("");

            marksField.setText("");

        });

    }
}
