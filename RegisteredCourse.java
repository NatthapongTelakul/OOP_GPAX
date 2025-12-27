public class RegisteredCourse {

    //attributes
    private double grade;
    private double score = -1;
    private Course course;
    private String type; //C W

    //methods
    private double scoreToGrade(double score) {
		if (score >= 80)
			return 4.0; // A
		else if (score >= 75)
			return 3.5; // B+
		else if (score >= 70)
			return 3.0; // B
		else if (score >= 65)
			return 2.5; // C+
		else if (score >= 60)
			return 2.0; // C
		else if (score >= 55)
			return 1.5; // D+
		else if (score >= 50)
			return 1.0; // D
		else
			return 0.0;
	}


    public double getGrade() {
        return grade;
    }
    
    public double getScore() {
        return score;
    }
    public void setScore(double score) {
        this.score = score;
		this.grade = this.scoreToGrade(score);
    }
    
    public Course getCourse() {
        return course;
    }
    public void setCourse(Course course) {
        this.course = course;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }
}
