import java.util.Date;

class Student {
    int id;
    String name;
    String program;

    Student(int id, String name, String program) {
        this.id = id;
        this.name = name;
        this.program = program;
    }

    void getId() {
        System.out.println("Student ID: " + id);
    }

    void getName() {
         System.out.println("Student name: " + name);
    }

    void getProgram() {
         System.out.println("Student n;ame: " + program);
    }
}

class CourseOffering {
    int studentId;
    int courseId;
    Date time;
    int roomId;
    int number;
    int sectionNo;
    String semester;
    int instructorId;

    CourseOffering(int studentId, int courseId, Date time, int roomId, int number, int sectionNo, String semester) {
        this.studentId = studentId;
        this.courseId = courseId;
        this.time = time;
        this.roomId = roomId;
        this.number = number;
        this.sectionNo = sectionNo;
        this.semester = semester;
    }

    void getStudentId() {
         System.out.println("Course id : " + studentId);
    }

    void getInstructorId() {
         System.out.println("Course Instructor : " + instructorId);
    }

    void getCourseId() {
         System.out.println("Course Id : " + courseId);
    }

    void getTime() {
        System.out.println("Course time: " + time);
    }
}

class Instructor {
    int instructorId;
    String name;
    String department;
    String title;

    Instructor(int instructorId, String name, String title, String department) {
        this.instructorId = instructorId;
        this.name = name;
        this.title = title;
        this.department = department;
    }

    void getInstructorId() {
        System.out.println("Instructor Id:" + instructorId);
    }

     void getDepartment() {
        System.out.println("Department: " + department);
    }

     void getTitle() {
        System.out.println("Instructor title:" + title);
    }
}

class Course {
    int courseId;
    String syllabus;
    String courseTitle;
    String credits;
    String prerequisite;

    Course(int courseId, String syllabus, String courseTitle, String credits, String prerequisite) {
        this.courseId = courseId;
        this.syllabus = syllabus;
        this.courseTitle = courseTitle;
        this.credits = credits;
        this.prerequisite = prerequisite;
    }

    void getCourseId() {
        System.out.println("Course id: " + courseId);
    }

    void getCourseTitle() {
        System.out.println("Course title: " + courseTitle);
    }

} 

public class Practice_Problem_7 {
    public static void main(String[] args) {
        Student s = new Student(4, "A", "SWE");
        Instructor i = new Instructor(101, "C", "Pforfessor", "SWE");
        Course c = new Course(701, "OOP syllabus", "OOP", "3", "SPL");
        CourseOffering o = new CourseOffering(4, 101, new Date(), 2, 404, 2026, "F");

        s.getName();
        s.getProgram();
        i.getInstructorId();
        c.getCourseTitle();
        o.getTime();
    }
}