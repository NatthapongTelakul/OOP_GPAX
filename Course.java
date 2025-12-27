import java.util.ArrayList;
import java.util.List;

public class Course {
    
    private String courseID;
    private String courseName;
    private int credit;
    private List<Lecturer> lecturers = new ArrayList<>();
    // private Lecturer lecturer;

    // contructors
    public Course() {
        // System.out.println("Course()\n");
    }

    // Overload contructors
    public Course(String courseID, String courseName, int credit, List<Lecturer> lecturers) {
        this.courseID = courseID;
        this.courseName = courseName;
        this.credit = credit;
        this.lecturers = lecturers;
    }


    public String getCourseID(){
        return courseID;
    }
    
    public String getCourseName(){
        return courseName;
    }

    public int getCredit(){
        return credit;
    }
    
    public List<Lecturer> getLecturers() {
        return lecturers;
    }



    // public string 
    //methods
    public void printInfo(){
        System.out.println("courseID: " + courseID);
        System.out.println("courseName: " + courseName);
        System.out.println("credit: " + credit);
        // System.out.println("lecturerID: " + lecturerID);
        // System.out.println("lecturerName: " + lecturerName);
    }

    public void setCourseID(String courseID) {
        this.courseID = courseID;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    public void setCredit(int credit) {
        this.credit = credit;
    }

    public void setLecturers(List<Lecturer> lecturers) {
        this.lecturers = lecturers;
    }

    // public Lecturer getLecturer() {
    //     return lecturer;
    // }

    // public void setLecturer(Lecturer lecturer) {
    //     this.lecturer = lecturer;
    // }


}