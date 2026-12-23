package exampleTest.chater07_2.contrller;

import java.util.ArrayList;
import java.util.List;

import exampleTest.chater07_2.model.Student;

//뷰로부터 요청을 받으면 -> 데이터(모델)를 가져와서 연산기능 -> 뷰에 제공
public class StudentControoller {
	// 인멤
	private static int CUT_LINE =60;
	private List<Student> ls;

	// 디생,매생,통합
	public StudentControoller() {
		this.ls = new ArrayList<Student>();
	}

	//
	public List<Student> getLs() {
		return ls;
	}

	public void setLs(List<Student> ls) {
		this.ls = ls;
	}

	// 멤버정보로드함수
	public void studentLoad() {
		ls.add(new Student( "김길동", "자바", 100,1));
		ls.add(new Student( "박길동", "디비", 50,2));
		ls.add(new Student( "이길동", "자바", 85,3));
		ls.add(new Student( "저길동", "자바", 60,4));
		ls.add(new Student( "홍길동", "자바", 20,5));
	}

	//학생성적계산(총점,평균)
	public double[] studentScorePrint() {
		double[] totalAverage = new double[2];
		double total = 0.0;
		for (Student s : ls) {
			total = total + s.getScore();
		}
		double average = total / ls.size();
		totalAverage[0] = total;
		totalAverage[1] = average;
		
		return totalAverage;
	}
	
	//학생합격상태
	public String[] studentPassPrint() {
		String[] passArr = new String[ls.size()];
		for (int i = 0; i < ls.size(); i++) {
			Student s = ls.get(i);
			if (s.getScore() > CUT_LINE) {
				passArr[i] = String.format("%s님 합격",s.getName());
			} else {
				passArr[i] = String.format("%s님 불합격",s.getName());

			}
		}
		return passArr;
	}
	 
	//학생정보검색
	public List<Student> studentFind(String name){
		List<Student> findStudents = new ArrayList<Student>();
		for (Student student : ls) {
			if (student.getName().equals(name)) {
				findStudents.add(student);
			}
		}
		return findStudents;
	}
}
