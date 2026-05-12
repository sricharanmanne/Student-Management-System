package util;

import model.Student;

import java.io.*;
import java.util.ArrayList;

public class FileUtil {

    // SAVE STUDENT TO FILE
    public static void saveStudent(Student student) {

        try {

            FileWriter writer =
                    new FileWriter(
                            "students.txt",
                            true
                    );

            writer.write(
                    student.getId() + "," +
                            student.getName() + "," +
                            student.getDepartment() + "," +
                            student.getMarks() + "\n"
            );

            writer.close();

        } catch (IOException e) {

            e.printStackTrace();
        }
    }

    // LOAD STUDENTS FROM FILE
    public static ArrayList<String[]> loadStudents() {

        ArrayList<String[]> students =
                new ArrayList<>();

        try {

            BufferedReader reader =
                    new BufferedReader(
                            new FileReader(
                                    "students.txt"
                            )
                    );

            String line;

            while((line = reader.readLine()) != null) {

                students.add(
                        line.split(",")
                );
            }

            reader.close();

        } catch (Exception e) {

            e.printStackTrace();
        }

        return students;
    }
}
