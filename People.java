public class People {
	// attributes
	private String identificationNumber;
	public String fullName;
	public String nickName;
	protected double height;
	protected double weight;
	protected double BMI;
	protected String WeightStatus;
	

	// constructors
	public People() {
		// System.out.println("People()\n");

	} // default constructor

	// overloading constructors
	public People(String identificationNumber) {
		this.identificationNumber = identificationNumber;
	}

	public People(String identificationNumber, String fullName) {
		this.identificationNumber = identificationNumber;
		this.fullName = fullName;
	}

	// methods
	public void greeting() {
		System.out.println("Sawasdee ja\n");
	}

	public void greeting(String greetingString) {
		System.out.println("Sawasdee ja " + greetingString);
	}

	// Setter/getter methods
	public void setIdentifyNumber(String identificationNumber) {
		this.identificationNumber = identificationNumber;
	}

	public String getIdentifyNumber() {
		return identificationNumber;
	}

	public void setFullName(String fullName) {
		this.fullName = fullName;
	}
	public void setNickName(String nickName) {
		this.nickName = nickName;
	}

	public void setWeight(double weight) {
		this.weight = weight;
	}

	public double getWeight(){
		return weight;
	}

	public void setHeight(double height) {
		this.height = height;
	}

	public double getHeight(){
		return height;
	}
	
	public void setBMI(double BMI) {
		this.BMI = BMI;
	}

	public void calBMI() {
        double BMI = weight / ((height / 100) * (height / 100));
        setBMI(BMI);
    }

	public double calBMI(double height, double weight) {
		double tempBMI;
		tempBMI = BMI;
		return tempBMI;
		// BMI = 17.5; wrong logic
	}

	public void calBMI(People people) {
		System.out.println("calBMI(People people)");
		// people.getHeight();
		// people.getWeight();
		double tempBMI =people.getWeight()/((people.getHeight()/100)*(getHeight()/100));
		people.setBMI(tempBMI);
	}
	
	public void BMIcategory(){
		if(BMI <= 18.4){
			this.WeightStatus = "Underweight";
		}
		else if(BMI >= 18.5 && BMI <= 24.9){
			this.WeightStatus = "Normal";
		}
		else if(BMI >= 25.0 && BMI <= 39.9){
			this.WeightStatus = "Overweight";
		}
		else if(BMI >= 40.0){
			this.WeightStatus = "Obese";
		}
		else{
			this.WeightStatus = "NULL";
		}
	}

	public void printInfo() {
		System.out.println("ID: " + identificationNumber);
		System.out.println("Fullname: " + fullName);
		System.out.println("Nick name: " + nickName);
		System.out.println("Height: " + height);
		System.out.println("Weight: " + weight);
		System.out.println("BMI: " + BMI);
		System.out.println("Weight Status: " + WeightStatus);
		System.out.println();
	}
}