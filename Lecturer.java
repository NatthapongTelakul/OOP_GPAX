public class Lecturer {
    //attributes
    public String LecturerName;
    public String LecturerID;


    // contructors
    public Lecturer(){
        // System.out.println("Lecturer()\n");
    }
    
    // Overload contructors
    public Lecturer(String LecturerID, String LecturerName){
        this.LecturerName = LecturerName;
        this.LecturerID = LecturerID;
    }

    //methods
    public String getLecturerName(){
        return LecturerName;
    }

    public String getLecturerID(){
        return LecturerID;
    }
}