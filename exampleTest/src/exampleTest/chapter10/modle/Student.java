package exampleTest.chapter10.modle;

import java.util.Objects;

public class Student implements Comparable<Student> {

	public static final int SUBJECT_COUNT = 3;
	private String name;
	private int id;
	private int kor;
	private int eng;
	private int math;
	private int total;
	private double avg;
	private int rank;

	public Student(int id, String name) {
		this(id, name, 0, 0, 0);
	}

	public Student(int id, String name, int kor, int eng, int math) {
		this.name = name;
		this.id = id;
		this.kor = kor;
		this.eng = eng;
		this.math = math;
		this.rank = 1;
		calcScore();
	}

	// 총점 및 평균 자동 계산 메서드
	public void calcScore() {
		this.total = this.kor + this.eng + this.math;
		this.avg = this.total / 3.0;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public int getKor() {
		return kor;
	}

	public void setKor(int kor) {
		this.kor = kor;
		calcScore();
	}

	public int getEng() {
		return eng;
	}

	public void setEng(int eng) {
		this.eng = eng;
		calcScore();
	}

	public int getMath() {
		return math;
	}

	public void setMath(int math) {
		this.math = math;
		calcScore();
	}

	public int getTotal() {
		return total;
	}

	public void setTotal(int total) {
		this.total = total;
	}

	public double getAvg() {
		return avg;
	}

	public void setAvg(double avg) {
		this.avg = avg;
	}

	public int getRank() {
		return rank;
	}

	public void setRank(int rank) {
		this.rank = rank;
	}

	// hashCode, equals : 두개의 객체가 같은지를 비교
	@Override
	public int hashCode() {
		return Objects.hash(id);
	}

	@Override
	public boolean equals(Object obj) {
		if (!(obj instanceof Student)) {
			return false;
		}
		Student s = (Student) obj;
		return this.id == s.id;
	}

	@Override
	public String toString() {
		String.format("%.2f", this.avg);
		return String.format("번호: %d | 이름: %s | 국어: %d | 영어: %d | 수학: %d | 총점: %d | 평균: %.2f | 석차: %d", id, name, kor, eng,
		    math, total, avg, rank);
	}

	@Override
	public int compareTo(Student o) {

		return this.id - o.id;
	}
}