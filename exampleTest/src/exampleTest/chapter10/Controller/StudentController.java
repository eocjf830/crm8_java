package exampleTest.chapter10.Controller;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import exampleTest.chapter10.Model.DescTotal;
import exampleTest.chapter10.Model.Student;

public class StudentController {
	private List<Student> list = new ArrayList<>();
	
	//1. 학생 성적 (이름 번호 과목 점수)
	public int addStudent(Student student) {
		list.add(student);
		updateRank();
		return 1;
	}
	
	//2. 전체 학생 성적 출력 및 등록된정보가 없음.
	public List<Student> printAll() {
		return list;
	}
	
	//3. 학생 성적 검색 및 해당 이름의 해당 없음 
	public Student searchStudent(String name) {
		for (Student s : list) {
			if (s.getName().equals(name)) {
				return s;
			}
		}
		return null;
	}
	
	//4. 학생 성적 삭제 및 이름 삭제
	public Student removeStudent(String name) {
		for (int i = 0; i < list.size(); i++) {
			if (list.get(i).getName().equals(name)) {
				Student removed = list.remove(i);
				updateRank();
				return removed;
			}
		}
		return null;
	}
	
	//5. 학생 성적 및 수정
	public Student updateStudent(String name, Student student) {
		for (int i = 0; i < list.size(); i++) {
			if (list.get(i).getName().equals(name)) {
				Student old = list.set(i, student);
				updateRank();
				return old;
			}
		}
		return null;
	}
	//총점 내림차순 정렬
	public int sortByTotalDesc() {
		if (list.isEmpty()) {
			return 0;
		}
		Collections.sort(list, new DescTotal());
		updateRank();
		return 1;
	}

	// 석차 자동 계산 (동점자 동일 석차 처리)
	private void updateRank() {
		for (int i = 0; i < list.size(); i++) {
			int rank = 1;
			for (int j = 0; j < list.size(); j++) {
				if (list.get(j).getTotal() > list.get(i).getTotal()) {
					rank++;
				}
			}
			list.get(i).setRank(rank);
		}
	}
}
