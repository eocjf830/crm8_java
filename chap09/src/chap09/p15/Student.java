package chap09.p15;

public class Student {
	private String name;
	private int kor;
	private int eng;
	private int math;

	// 정적멤버변수 공통인 학교이름을 부여한다.
	public static String shooLname;
	public static int studentObjectcont = 0;

	// 매생, 디생
	public Student() {
		this(null, 0, 0, 0);
	}

	public Student(String name, int kor, int eng, int math) {
		super();
		Student.studentObjectcont++;
		this.name = name;
		this.kor = kor;
		this.eng = eng;
		this.math = math;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getKor() {
		return kor;
	}

	public void setKor(int kor) {
		this.kor = kor;
	}

	public int getEng() {
		return eng;
	}

	public void setEng(int eng) {
		this.eng = eng;
	}

	public int getMath() {
		return math;
	}

	public void setMath(int math) {
		this.math = math;
	}

	public static String getShooLname() {
		return shooLname;
	}

	public static void setShooLname(String shooLname) {
		Student.shooLname = shooLname;
	}

	public static int getStudentObjectcont() {
		return studentObjectcont;
	}

	public static void setStudentObjectcont(int studentObjectcont) {
		Student.studentObjectcont = studentObjectcont;
	}

	public int total() {
		return this.eng + this.kor + this.math;

	}

	public double average() {
		return total() / 3.0;

	}

	@Override
	public String toString() {
		String strData = String.format("total = %d, avr = %.2f, 학교명 = %s", total(), average(), Student.shooLname);
		return "Student [name=" + name + ", kor=" + kor + ", eng=" + eng + ", math=" + math + "," + strData + "]";
	}
}
