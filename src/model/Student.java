package model;

public class Student {

    private String id;

    private String name;

    private String department;

    private String marks;

    public Student(
            String id,
            String name,
            String department,
            String marks
    ) {

        this.id = id;

        this.name = name;

        this.department = department;

        this.marks = marks;
    }

    public String getId() {

        return id;
    }

    public String getName() {

        return name;
    }

    public String getDepartment() {

        return department;
    }

    public String getMarks() {

        return marks;
    }
}
