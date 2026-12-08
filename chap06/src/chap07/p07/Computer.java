package chap07.p07;

public class Computer {
	//멤버변수
	String name;
	int lecture;
	int no;
	boolean gender;
	int information;
	int general;
	int powerPoint;
	int excel;
	
	//디생
	public Computer() {
	}
	//매생
	
	public Computer(String name, int lecture, int no, boolean gender, int information, int general, int powerPoint,
	    int excel) {
		super();
		this.name = name;
		this.lecture = lecture;
		this.no = no;
		this.gender = gender;
		this.information = information;
		this.general = general;
		this.powerPoint = powerPoint;
		this.excel = excel;
	}

	//멤버함수(getter, setter)
	public String getName() {
		return name;
	}

	public int getLecture() {
		return lecture;
	}

	public void setLecture(int lecture) {
		this.lecture = lecture;
	}

	public int getNo() {
		return no;
	}

	public void setNo(int no) {
		this.no = no;
	}

	public boolean isGender() {
		return gender;
	}

	public void setGender(boolean gender) {
		this.gender = gender;
	}

	public int getInformation() {
		return information;
	}

	public void setInformation(int information) {
		this.information = information;
	}

	public int getGeneral() {
		return general;
	}
	
	public void setGeneral(int general) {
		this.general = general;
	}

	public int getPowerPoint() {
		return powerPoint;
	}

	public void setPowerPoint(int powerPoint) {
		this.powerPoint = powerPoint;
	}
	

	public void setExcel(int excel) {
		this.excel = excel;
	}
	public int getExcel() {
		return excel;
	}

	public void setName(String name) {
		this.name = name;
	}
	
	public int total( ) {
		return information + general + powerPoint+ excel;
	}
	public double average() {
		return (information+ general+ powerPoint+ excel) / 4.0;
	}

	@Override
	public String toString() {
		String strAverge = String.format("%.4f",average());
		return "Score [" + name + ", " + lecture + ", " + no + ", " + gender + ", "
		    + information + ", " + general + ", " + powerPoint+", "+excel+"," + total()+", "+strAverge+ "]";
	}
	
}
