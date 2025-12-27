import java.util.ArrayList;
import java.util.List;


public class Term {
    private int semester;
    private int year;
    private List<RegisteredCourse> registeredCourses = new ArrayList<>();
    private double GPA = 0.0;








    public Term() {

    }

    // public void openTermData(Student student){
    //     System.out.println("=====================================");
    //     System.out.println("Term: " + semester + "/" + year);
    //     if (registeredCourses.isEmpty()) {
    //         //Register
    //         OpenCourses(student);
    //     }
    //     else{
    //         //Show RegisteredCourses Data, GPA
    //         System.out.println("Registered Course: ");
    //         int i = 1;
    //         for(RegisteredCourse registeredCourse : registeredCourses){
    //             System.out.println();
    //             System.out.println(i + "." + registeredCourse.getCourse().getCourseID() + 
    //                                 " " + registeredCourse.getCourse().getCourseName() + 
    //                                 " credit:" + registeredCourse.getCourse().getCredit());
    //             System.out.println( "\tLecturer: ");
    //             for (Lecturer lecturer : registeredCourse.getCourse().getLecturers()) {
    //                 System.out.print("\t-" + lecturer.getLecturerName());
    //                 System.out.println();
    //             }
    //             double t_grade = registeredCourse.getGrade();
    //             String s_grade = gradeToString(t_grade);
    //             System.out.println( "\tGrade: " + s_grade);
    //             System.out.println();
    //             i++;
    //         }

    //         System.out.println( "GPA: " + GPA);
    //     }

    // }

	// public void OpenCourses(Student student){
    //     System.out.println("=====================================");
	// 	System.out.println("Available Course in term: " + semester + "/" + year);

	// 	int i = 1;
	// 	int n = 2;
	// 	if(student.getOpenCourses().isEmpty()){
    //         System.out.println("-No course available-");
    //         System.out.println(i + ".Finish Register");
	// 		System.out.println(n + ".Back to TermRecords");
    //     }
    //     else{
	// 		for(Course course : student.getOpenCourses()){
	// 			System.out.println();
	// 			System.out.println(i + "." + course.getCourseID() + " " + course.getCourseName() + 
	// 								" credit:" + course.getCredit());
	// 			System.out.println( "\tLecturer: ");
	// 			for (Lecturer lecturer : course.getLecturers()) {
	// 				System.out.print("\t-" + lecturer.getLecturerName());
	// 				System.out.println();
	// 			}
	// 			System.out.println();
	// 			i++;
	// 			n++;
	// 		}

	// 		System.out.println(i + ".Finish Register");
	// 		System.out.println(n + ".Back to TermRecords");
    //     }

	// 	int exit = 0;
	// 	while(exit == 0){
    //         System.out.println("Enter Number To Select: ");
    //         // int number = scanner3.nextInt();
    //         // scanner3.nextLine();
    //         if(number == i){
	// 			FinishRegister(student); 
	// 			exit = 1;
	// 		}
	// 		else if(number == n){  
				
	// 			for(int a = 0 ; a < registeredCourses.size() ; a++){
	// 				student.getOpenCourses().add(registeredCourses.get(a).getCourse());
	// 			}

    //             for (int a = registeredCourses.size() - 1; a >= 0; a--) {
    //                 registeredCourses.remove(a);
    //             }
                
    //             student.getTermRecord().openTermRecord(student);    //Back to TermRecords
	// 			exit = 1;
	// 		}
    //         else if(number > 0 && number < i){
    //             Register(number,student);
	// 			OpenCourses(student);
    //             exit = 1;
    //         }
    //         else{
    //             System.out.println("Invalid input,Please try again");
    //             exit = 0;
    //         }
    //     }
	// }


	// public void Register(int number, Student student){
    //     // If registeredCourses is empty, add a new course to the list
    //     registeredCourses.add(new RegisteredCourse());

    //     int last = registeredCourses.size() - 1;

	// 	registeredCourses.get(last).setCourse(student.getOpenCourses().get(number-1));
	// 	student.getOpenCourses().remove(number-1);

    //     System.out.println("=====================================");
    //     System.out.println("Choosed Course: " + registeredCourses.get(last).getCourse().getCourseID() 
    //                         + " " + registeredCourses.get(last).getCourse().getCourseName());
        
    //     //Enter Score
    //     int exit = 0;
    //     while (exit == 0) {
    //         System.out.println("Enter score (0-100): ");
    //         // double number1 = scanner3.nextDouble();
    //         // scanner3.nextLine();
    //         if (number1 < 0 || number1 > 100) {
    //             System.out.println("Invalid input, Please Enter number from 0 to 100.");
    //             exit = 0;
    //         } else {
    //             System.out.println("=====================================");
    //             registeredCourses.get(last).setScore(number1);
    //             System.out.println("Score has been saved.");
    //             calculateGPA();
    //             student.calculateGPAX(student.getTermRecord().getTerms());
    //             exit = 1;
    //         }
    //     }

    //     // Print all registered courses
    //     System.out.println("=====================================");
	// 	System.out.println("Registered Courses: ");
	// 	int i = 1;
	// 	for(RegisteredCourse registeredCourse : registeredCourses){
	// 		System.out.println();
	// 		System.out.println(i + "." + registeredCourse.getCourse().getCourseID() + 
    //                             " " + registeredCourse.getCourse().getCourseName() + 
	// 							" credit:" + registeredCourse.getCourse().getCredit());
	// 		System.out.println( "\tLecturer: ");
	// 		for (Lecturer lecturer : registeredCourse.getCourse().getLecturers()) {
	// 			System.out.print("\t-" + lecturer.getLecturerName());
	// 			System.out.println();
	// 		}
	// 		System.out.println();
	// 		i++;
	// 	}
	// }

	public void FinishRegister(Student student){
		if (registeredCourses.isEmpty()) {
            System.out.println("=====================================");
			System.out.println("Registered Course in term is empty,Please register course before finish.");
			System.out.println("=====================================");
            // OpenCourses(student);
		}
		else{
            System.out.println("=====================================");
			System.out.println("Register Finished.");
            System.out.println("=====================================");
		}
	}

    public String gradeToString(double grade){
		if (grade == 4.0){
            return "A"; // A
        }
		else if (grade == 3.5){
            return "B+"; // B+
        }
		else if (grade == 3.0){
			return "B"; // B
        }
		else if (grade == 2.5){
			return "C+"; // C+
        }
		else if (grade == 2.0){
			return "C"; // C
        }
		else if (grade == 1.5){
			return "D+"; // D+
        }
		else if (grade >= 1.0){
			return "D"; // D
        }
		else{
			return "F";
        }
    }

    public void calculateGPA() {
        int credits = 0;
        int creditsum = 0;
        double Grade = 0;
        double GradePoint = 0;
        double GPA = 0.0;

        for (int i = 0 ; i < registeredCourses.size() ; i++) {
            if(registeredCourses.get(i).getType() == "C"){
                Grade = registeredCourses.get(i).getGrade();
                credits = registeredCourses.get(i).getCourse().getCredit();
    
                GradePoint = GradePoint + (Grade * credits);
                creditsum = creditsum + credits;
            }
        }

        GPA = GradePoint / creditsum;
        this.GPA = GPA;
    }


    public int getYear(){
        return year;
    }

    public int getSemester(){
        return semester;
    }


    public double getGPA(){
        return GPA;
    }

    public void setGPA(double GPA){
        this.GPA = GPA;
    }


    public void printInfo(){
        System.out.println("Year : " + year);
        System.out.println("semester : " + semester);
        System.out.println("GPA : " + GPA);
    }

    public void setYear(int year) {
        this.year = year;
    }

    public void setSemester(int semester) {
        this.semester = semester;
    }














	
	// 1.1/2567
	// 2.2/2567
	// 3.Create new term
	// 4.Back to Student List
	// public void openTermRecord(Student student) {
	// 	System.out.println("=====================================");
	// 	if (termRecord.isEmpty()) {
	// 		System.out.println("TermRecords: " + student.fullName + "\t" + student.studentID +"\t" );
	// 	}
	// 	else {
	// 		double GPAX = student.getGPAX();
	// 		System.out.println("TermRecords: " + student.fullName + "\t" + student.studentID + "\t" 
	// 							+ "GPAX:" + GPAX );
	// 	}
	// 	int i = 1;
	// 	int n = 2;
	// 	if (this.termRecord.isEmpty()) {
	// 		System.out.println(i + ".Create new term");
	// 		System.out.println(n + ".Back to Student List");
	// 	} else {
	// 		for (Term term : this.termRecord) {
	// 			System.out.println(i + "." + term.getSemester() + "/" + term.getYear());
	// 			i++;
	// 			n++;
	// 		}
	// 		System.out.println(i + ".Create new term");
	// 		System.out.println(n + ".Back to Student List");
	// 	}

	// 	int exit = 0;
	// 	while (exit == 0) {
	// 		System.out.println("Enter Number To Select: ");
	// 		// int number1 = scanner3.nextInt();
	// 		// scanner3.nextLine();
	// 		if (number1 == i) {
	// 			if(student.getOpenCourses().isEmpty()){
	// 				System.out.println("=====================================");
	// 				System.out.println("Can not Create newterm:");
	// 				System.out.println("-No course available-"); /////aaaaaaaaaaaaaaa
	// 			}
	// 			else{
	// 				addTerm();
	// 			}
	// 			openTermRecord(student);
	// 			exit = 1;
	// 		} else if (number1 == n) {
	// 			// Go back to Student List
	// 			exit = 1;
	// 		} else if (number1 > 0 && number1 < i) {
	// 			this.termRecord.get(number1 - 1).openTermData(student);
	// 			exit = 1;
	// 		} else {
	// 			System.out.println("Invalid input,Please try again");
	// 			exit = 0;
	// 		}
	// 	}
	// }

	// public void addTerm(){
	// 	Term term = new Term();
	// 	term.setYear(this.year);
	// 	term.setSemester(this.semester);

	// 	this.semester = this.semester + 1;
    //     if (this.semester > 3) {
    //         this.year = year + 1;
	// 		this.semester = 1;
    //     }

	// 	termRecord.add(term);
	// }

    public List<RegisteredCourse> getRegisteredCourses(){
        return registeredCourses;
    }



}
