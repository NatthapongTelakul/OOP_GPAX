import java.util.ArrayList;
import java.util.List;

public class Student extends People {
    //attributes
    private List<Term> termRecord = new ArrayList<>();
    private List<Student> studentRecord = new ArrayList<>();
    private List<Course> OpenCourses = new ArrayList<>();
    
    // attributes
    public String studentID;
    public String major;
    public double GPAX;

    
	public List<Term> getTermRecord() {
		return termRecord;
	}

    // contructors
    public Student() {

    }

    // methods
    public void setStudentId(String studentID) {
        this.studentID = studentID;
    }

    public void setMajor(String major) {
        this.major = major;
    }

    public void setOpenCourse(List<Course> masterCourses){
		for(int i = 0 ; i < masterCourses.size() ; i++){
			Course OpenCourse = new Course();
			OpenCourse.setCourseID(masterCourses.get(i).getCourseID());
			OpenCourse.setCourseName(masterCourses.get(i).getCourseName());
			OpenCourse.setCredit(masterCourses.get(i).getCredit());
			OpenCourse.setLecturers(masterCourses.get(i).getLecturers());
			this.OpenCourses.add(OpenCourse);
		}
	}

    public List<Course> getOpenCourses(){
        return OpenCourses;
    }


    public void calculateGPAX(List<Term> termRecord) {
        int credit = 0;
        double gradepoint = 0;
        double sumGradepoint = 0;
        double sumCredits = 0;

        for (Term term : termRecord) {
            for(RegisteredCourse registeredCourse : term.getRegisteredCourses()){
                if(registeredCourse.getType() == "C" && registeredCourse.getScore() >= 0){
                    credit = registeredCourse.getCourse().getCredit();
                    sumCredits = sumCredits + credit;

                    gradepoint = credit * registeredCourse.getGrade();
                    sumGradepoint = sumGradepoint + gradepoint;
                }
            }
        }
        
        this.GPAX = sumGradepoint / sumCredits;
    }

    public double getGPAX(){
        return GPAX;
    }

    public Student getStudent(int number){
        return studentRecord.get(number - 1);
    }

    public void setStudentRecord(List<Student> studentRecord){
        this.studentRecord = studentRecord;
    }

    public List<Student> getStudentRecord(){
        return studentRecord;
    }

    public void setTermRecord(List<Term> termRecord){
        this.termRecord = termRecord;
    }

    public void printInfo() {
        super.printInfo();
        System.out.println("Student ID: " + studentID);
        System.out.println("Major: " + major);
        System.out.println();
    }
}