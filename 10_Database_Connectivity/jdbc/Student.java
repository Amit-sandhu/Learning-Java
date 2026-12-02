public class Student {
    private int id;
    private String name;
    private String email;
    private String course;
    private double marks;
    private String city;
    private boolean poison;

    public Student(int id, String name, String email, String course, double marks, String city) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.course = course;
        this.marks = marks;
        this.city = city;
        this.poison = false;
    }

    public Student(String name, String email, String course, double marks, String city) {
        this(0, name, email, course, marks, city);
    }

    private Student(boolean poison) {
        this.poison = poison;
    }

    public static Student makePoison() {
        return new Student(true);
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getCourse() {
        return course;
    }

    public double getMarks() {
        return marks;
    }

    public String getCity() {
        return city;
    }

    public boolean isPoison() {
        return poison;
    }
}
