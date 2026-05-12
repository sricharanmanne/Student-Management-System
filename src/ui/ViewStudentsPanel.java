package ui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import database.StudentDAO;
import model.Student;
import java.util.ArrayList;

public class ViewStudentsPanel extends JPanel {

    public ViewStudentsPanel() {

        setLayout(null);

        setBackground(new Color(40, 40, 40));

        JLabel title =
                new JLabel("View Students");

        title.setForeground(Color.WHITE);

        title.setFont(
                new Font("Arial", Font.BOLD, 28)
        );

        title.setBounds(40, 30, 300, 40);

        add(title);

        String[] columns = {
                "ID",
                "Name",
                "Department",
                "Marks"
        };

        DefaultTableModel tableModel =
                new DefaultTableModel(columns, 0);

        JTable studentTable =
                new JTable(tableModel);

        studentTable.setRowHeight(30);

        studentTable.setBackground(
                new Color(50, 50, 50)
        );

        studentTable.setForeground(Color.WHITE);

        studentTable.setGridColor(Color.GRAY);

        studentTable.setSelectionBackground(
                new Color(0, 120, 215)
        );

        JScrollPane scrollPane =
                new JScrollPane(studentTable);

        scrollPane.setBounds(40, 100, 850, 500);

        add(scrollPane);

        JButton deleteBtn =
                new JButton("Delete Student");

        deleteBtn.setBounds(350, 620, 220, 45);

        deleteBtn.setBackground(
                new Color(180, 50, 50)
        );

        deleteBtn.setForeground(Color.WHITE);

        deleteBtn.setFont(
                new Font("Arial", Font.BOLD, 16)
        );

        add(deleteBtn);

        deleteBtn.addActionListener(e -> {

            int selectedRow =
                    studentTable.getSelectedRow();

            if(selectedRow == -1) {

                JOptionPane.showMessageDialog(
                        null,
                        "Please Select a Student"
                );

                return;
            }

            String studentId =
                    tableModel.getValueAt(
                            selectedRow,
                            0
                    ).toString();

            StudentDAO.deleteStudent(studentId);

            tableModel.removeRow(selectedRow);

            JOptionPane.showMessageDialog(
                    null,
                    "Student Deleted Successfully"
            );

        });

        JButton updateBtn =
                new JButton("Update Student");

        updateBtn.setBounds(600, 620, 220, 45);

        updateBtn.setBackground(
                new Color(0, 153, 76)
        );

        updateBtn.setForeground(Color.WHITE);

        updateBtn.setFont(
                new Font("Arial", Font.BOLD, 16)
        );

        add(updateBtn);

        updateBtn.addActionListener(e -> {

            int selectedRow =
                    studentTable.getSelectedRow();

            if(selectedRow == -1) {

                JOptionPane.showMessageDialog(
                        null,
                        "Please Select a Student"
                );

                return;
            }

            String id =
                    tableModel.getValueAt(
                            selectedRow,
                            0
                    ).toString();

            String newName =
                    JOptionPane.showInputDialog(
                            "Enter New Name"
                    );

            String newDept =
                    JOptionPane.showInputDialog(
                            "Enter New Department"
                    );

            String newMarks =
                    JOptionPane.showInputDialog(
                            "Enter New Marks"
                    );

            Student student =
                    new Student(
                            id,
                            newName,
                            newDept,
                            newMarks
                    );

            StudentDAO.updateStudent(student);

            tableModel.setValueAt(
                    newName,
                    selectedRow,
                    1
            );

            tableModel.setValueAt(
                    newDept,
                    selectedRow,
                    2
            );

            tableModel.setValueAt(
                    newMarks,
                    selectedRow,
                    3
            );

            JOptionPane.showMessageDialog(
                    null,
                    "Student Updated Successfully"
            );

        });

        // LOAD FILE DATA

        ArrayList<Student> students =
                StudentDAO.getAllStudents();

        for(Student student : students) {

            tableModel.addRow(new Object[] {

                    student.getId(),
                    student.getName(),
                    student.getDepartment(),
                    student.getMarks()

            });
        }

    }
}
