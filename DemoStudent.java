import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;

public class DemoStudent {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Create Course
        List<Course> masterCourses = new ArrayList<>();
        Lecturer kasikrit = new Lecturer("2471", "Assist.Prof.Dr.Kasikrit Damkliang");
        Lecturer thakerng = new Lecturer("2472", "Assist.Prof.Dr.Thakerng Wongsirichot");
        Lecturer supasit = new Lecturer("2473", "Aj.Supasit Kajkamhang");
        Lecturer preecha = new Lecturer("2474", "Assist.Prof.Preecha Wonghirundecha");
        Lecturer suthira = new Lecturer("2475", "Dr.Suthira Plansangket");

        List<Lecturer> courseLecturers1 = new ArrayList<>();
        courseLecturers1.add(kasikrit);
        Course OOP = new Course("308-331", "OBJECT-ORIENT PROGRAM & APP", 3, courseLecturers1);
        masterCourses.add(OOP);

        List<Lecturer> courseLecturers2 = new ArrayList<>();
        courseLecturers2.add(thakerng);
        Course SA = new Course("308-311", "INFO SYS ANALYSIS& DESIGN", 3, courseLecturers2);
        masterCourses.add(SA);

        List<Lecturer> courseLecturers3 = new ArrayList<>();
        courseLecturers3.add(kasikrit);
        courseLecturers3.add(thakerng);
        courseLecturers3.add(supasit);
        Course seminar = new Course("308-323", "SEMI INFOR & COMMU TECHNOLOGY", 3, courseLecturers3);
        masterCourses.add(seminar);

        List<Lecturer> courseLecturers4 = new ArrayList<>();
        courseLecturers4.add(preecha);
        courseLecturers4.add(supasit);
        Course Database = new Course("308-321", "DATABASE MANAGEMENT SYSTEMS", 3, courseLecturers4);
        masterCourses.add(Database);

        List<Lecturer> courseLecturers5 = new ArrayList<>();
        courseLecturers5.add(suthira);
        Course Software = new Course("308-324", "SOFTWARE INTERACTIVE DESIGN", 3, courseLecturers5);
        masterCourses.add(Software);

        Student s = new Student();

        // add student (wan)
        Student wan = new Student();
        wan.setIdentifyNumber("1337");
        wan.setFullName("Wanraya Thongdeang");
        wan.setNickName("Wan");
        wan.setWeight(45);
        wan.setHeight(155);
        wan.calBMI();
        wan.BMIcategory();

        wan.setStudentId("6510210289");
        wan.setMajor("ICT");
        wan.printInfo();

        wan.setOpenCourse(masterCourses);

        // add wan in studentRecord
        s.getStudentRecord().add(wan);

        // add term1 for wan
        Term term1 = new Term();
        term1.setSemester(1);
        term1.setYear(2566);

        wan.getTermRecord().add(term1);

        RegisteredCourse wanCourse1 = new RegisteredCourse();
        wanCourse1.setCourse(Software);
        // wanCourse1.setScore(78.5);
        wanCourse1.setType("C");
        wan.getTermRecord().get(0).getRegisteredCourses().add(wanCourse1);

        RegisteredCourse wanCourse2 = new RegisteredCourse();
        wanCourse2.setCourse(OOP);
        // wanCourse2.setScore(70.5);
        wanCourse2.setType("C");
        wan.getTermRecord().get(0).getRegisteredCourses().add(wanCourse2);

        RegisteredCourse wanCourse3 = new RegisteredCourse();
        wanCourse3.setCourse(SA);
        // wanCourse3.setScore(63.5);
        wanCourse3.setType("C");
        wan.getTermRecord().get(0).getRegisteredCourses().add(wanCourse3);

        // add term2 for wan
        Term term2 = new Term();
        term2.setSemester(2);
        term2.setYear(2566);

        wan.getTermRecord().add(term2);

        RegisteredCourse wanCourse4 = new RegisteredCourse();
        wanCourse4.setCourse(seminar);
        // wanCourse4.setScore(75.5);
        wanCourse4.setType("C");
        wan.getTermRecord().get(1).getRegisteredCourses().add(wanCourse4);

        RegisteredCourse wanCourse5 = new RegisteredCourse();
        wanCourse5.setCourse(Database);
        // wanCourse5.setScore(50.5);
        wanCourse5.setType("C");
        wan.getTermRecord().get(1).getRegisteredCourses().add(wanCourse5);

        // add student (non)
        Student non = new Student();
        non.setIdentifyNumber("1338");
        non.setFullName("Pirapat Boukaw");
        non.setNickName("non");
        non.setWeight(55);
        non.setHeight(180);
        non.calBMI();
        non.BMIcategory();

        non.setStudentId("6510210233");
        non.setMajor("IT");
        non.printInfo();

        non.setOpenCourse(masterCourses);

        // add non in studentRecord
        s.getStudentRecord().add(non);

        // add term1 for non
        Term nonTerm1 = new Term();
        nonTerm1.setSemester(1);
        nonTerm1.setYear(2566);

        non.getTermRecord().add(nonTerm1);

        RegisteredCourse nonCourse1 = new RegisteredCourse();
        nonCourse1.setCourse(OOP);
        // nonCourse1.setScore(80.5);
        nonCourse1.setType("C");
        non.getTermRecord().get(0).getRegisteredCourses().add(nonCourse1);

        RegisteredCourse nonCourse2 = new RegisteredCourse();
        nonCourse2.setCourse(SA);
        // nonCourse2.setScore(63.5);
        nonCourse2.setType("C");
        non.getTermRecord().get(0).getRegisteredCourses().add(nonCourse2);

        RegisteredCourse nonCourse3 = new RegisteredCourse();
        nonCourse3.setCourse(seminar);
        // nonCourse3.setScore(70.5);
        nonCourse3.setType("C");
        non.getTermRecord().get(0).getRegisteredCourses().add(nonCourse3);

        RegisteredCourse nonCourse4 = new RegisteredCourse();
        nonCourse4.setCourse(Database);
        // nonCourse4.setScore(55.5);
        nonCourse4.setType("C");
        non.getTermRecord().get(0).getRegisteredCourses().add(nonCourse4);

        RegisteredCourse nonCourse5 = new RegisteredCourse();
        nonCourse5.setCourse(Software);
        // nonCourse5.setScore(75.5);
        nonCourse5.setType("C");
        non.getTermRecord().get(0).getRegisteredCourses().add(nonCourse5);

        int number = 0;
        int exitp = 0;
        while (exitp == 0) {

            System.out.println("=====================================");
            System.out.println("Student List");

            int i = 1;
            for (Student student : s.getStudentRecord()) {
                System.out.println(i + "." + student.fullName + "\t" + student.studentID + "\t" + student.major);
                i++;
            }
            System.out.println(i + ".End Program");

            int a = 1;
            int exit = 0;
            int number1 = 0;
            while (exit == 0) {
                System.out.println("Enter Number To Select: ");
                number = scanner.nextInt();
                scanner.nextLine();
                if (number == i) {
                    System.out.println("The Program has ended.");
                    System.exit(0);
                    exit = 1;
                    exitp = 1;
                } else if (number > 0 && number < i) {
                    System.out.println("=====================================");
                    System.out.println("TermRecord:");
                    List<Term> termRecord = s.getStudentRecord().get(number - 1).getTermRecord();

                    for (Term term : termRecord) {
                        System.out.println(a + "." + term.getSemester() + "/" + term.getYear());
                        a++;
                    }
                    System.out.println("Enter Number To Select: ");
                    number1 = scanner.nextInt();
                    scanner.nextLine();
                    exit = 1;
                } else {
                    System.out.println("Invalid input,Please try again");
                    exit = 0;
                }
            }

            // loop show termData
            int exit2 = 0;
            while (exit2 == 0) {

                if (number1 > 0 && number1 < a) {
                    // Print all registered courses
                    System.out.println("=====================================");
                    System.out.println("Registered Courses: ");

                    List<Term> termRecord = new ArrayList<>();
                    termRecord = s.getStudentRecord().get(number - 1).getTermRecord();

                    int m = 1;
                    int j = 1;
                    for (RegisteredCourse registeredCourse : termRecord.get(number1 - 1).getRegisteredCourses()) {
                        System.out.println();
                        System.out.println(m + "." + registeredCourse.getCourse().getCourseID() +
                                " " + registeredCourse.getCourse().getCourseName() +
                                " Credit: " + registeredCourse.getCourse().getCredit() +
                                " Type: " + registeredCourse.getType());
                        System.out.println("\tLecturer: ");
                        for (Lecturer lecturer : registeredCourse.getCourse().getLecturers()) {
                            System.out.print("\t-" + lecturer.getLecturerName());
                            System.out.println();
                        }
                        System.out.println();
                        m++;
                        j++;
                    }

                    System.out.println(j + ".Finish Withdraw");

                    System.out.println("=====================================");
                    System.out.println("Enter Number To Withdraw: ");
                    int number2 = scanner.nextInt();
                    scanner.nextLine();

                    if (number2 > 0 && number2 < m) {
                        System.out.println("Withdraw: "
                                + termRecord.get(number1 - 1).getRegisteredCourses().get(number2 - 1).getCourse()
                                        .getCourseID()
                                + "  " + termRecord.get(number1 - 1).getRegisteredCourses().get(number2 - 1).getCourse()
                                        .getCourseName());
                        s.getStudentRecord().get(number - 1).getTermRecord().get(number1 - 1).getRegisteredCourses()
                                .get(number2 - 1).setType("W");
                        exit2 = 0;
                    } else if (number2 == j) {
                        System.out.println("=====================================");
                        System.out.println("Finish withdraw");
                        exit2 = 1;
                    } else {
                        System.out.println("Invalid input,Please try again");
                        exit2 = 0;
                    }
                } else {
                    System.out.println("Invalid input,Please try again");
                    exit2 = 0;
                }
            }

            List<Term> termRecord1 = new ArrayList<>();
            termRecord1 = s.getStudentRecord().get(number - 1).getTermRecord();
            if (termRecord1.get(number1 - 1).getRegisteredCourses().get(0).getScore() == -1) {
                // Enter score
                System.out.println("=====================================");
                System.out.println("Enter score in Courses: ");

                int l = 1;
                for (RegisteredCourse registeredCourse : termRecord1.get(number1 - 1).getRegisteredCourses()) {
                    System.out.println();
                    System.out.println(l + "." + registeredCourse.getCourse().getCourseID() +
                            " " + registeredCourse.getCourse().getCourseName() +
                            " Credit: " + registeredCourse.getCourse().getCredit() +
                            " Type: " + registeredCourse.getType());
                    System.out.println();

                    int exit3 = 0;
                    double score = 0;
                    while (exit3 == 0) {
                        System.out.println("Enter score: ");
                        score = scanner.nextDouble();
                        scanner.nextLine();
                        if (score >= 0 && score <= 100) {
                            registeredCourse.setScore(score);
                            exit3 = 1;
                        } else {
                            System.out.println("Invalid input,Please input 0 to 100 only");
                            exit3 = 0;
                        }
                    }

                    l++;
                }
            } else {
                // loop show termData after withdraw
                int exit1 = 0;
                while (exit1 == 0) {
                    if (number1 > 0 && number1 < a) {
                        // Print all registered courses
                        System.out.println("=====================================");
                        System.out.println("Registered Courses: ");

                        List<Term> termRecord = new ArrayList<>();
                        termRecord = s.getStudentRecord().get(number - 1).getTermRecord();

                        int k = 1;
                        for (RegisteredCourse registeredCourse : termRecord.get(number1 - 1).getRegisteredCourses()) {
                            System.out.println();
                            System.out.println(k + "." + registeredCourse.getCourse().getCourseID() +
                                    " " + registeredCourse.getCourse().getCourseName() +
                                    " Credit: " + registeredCourse.getCourse().getCredit() +
                                    " Type: " + registeredCourse.getType());
                            System.out.println("\tLecturer: ");
                            for (Lecturer lecturer : registeredCourse.getCourse().getLecturers()) {
                                System.out.print("\t-" + lecturer.getLecturerName());
                                System.out.println();
                            }
                            double d_grade = registeredCourse.getGrade();
                            String s_grade = termRecord.get(number1 - 1).gradeToString(d_grade);
                            System.out.println("\tGrade: " + s_grade);
                            System.out.println();
                            k++;
                        }

                        termRecord.get(number1 - 1).calculateGPA();
                        System.out.println("GPA: " + termRecord.get(number1 - 1).getGPA());

                        s.getStudentRecord().get(number - 1).calculateGPAX(termRecord);
                        System.out.println("GPAX: " + s.getStudentRecord().get(number - 1).getGPAX());

                        exit1 = 1;
                    } else {
                        System.out.println("Invalid input,Please try again");
                        exit1 = 0;
                    }
                }
            }

        }

        scanner.close();
    } // end main
}