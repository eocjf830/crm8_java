package exampleTest.chater07_2.view;

import java.util.List;
import java.util.Scanner;

import exampleTest.chater07_2.contrller.StudentControoller;
import exampleTest.chater07_2.model.Student;

public class StudentView {

	private StudentControoller sc;
	private Scanner scan;

	public StudentView() {
		sc = new StudentControoller();
		scan = new Scanner(System.in);
	}

	public StudentControoller getSc() {
		return sc;
	}

	public void setSc(StudentControoller sc) {
		this.sc = sc;
	}

	public void studentMenu() {
		boolean exitFlag = false;
		while (!exitFlag) {
			System.out.printf("1.학생정보출력, 2.학생성적출력, 3.성적결과출력, 4.학생정보로드 5.학생정보검색 6.종료 \n");
			System.out.print(">>");
			int no = Integer.parseInt(scan.nextLine());
			switch (no) {
			case 1:
				// 학생정보출력
				System.out.printf("1.학생 정보출력 \n");
				studentInfoPrint();
				break;
			case 2:
				// 학생성적출력
				System.out.printf("2.학생 성적출력 \n");
				studentScorePrint();
				break;
			case 3:
				// 성적결과출력
				System.out.printf("3.성적결과출력 \n");
				studentPassPrint();
				break;
			case 4:
				// 성적결과출력
				System.out.printf("4.학생정보로드 \n");
				sc.studentLoad();
				break;
			case 5:
				// 학생정보검색
				System.out.printf("5.학생정보검색 \n");
				studentFind();
				break;
			case 6:
				System.out.printf("6.종료 \n");
				exitFlag = true;
				// 종료
				break;
			default:
				// 잘못입력 다시입력요청
				System.out.printf("잘못입력되었습니다. 다시입력해주세요 \n");
				break;
			}
		}
	}

	// 1.학생 정보 출력
	public void studentInfoPrint() {
		List<Student> ls = sc.getLs();
		for (Student student : ls) {
			System.out.printf("%s\n", student);
		}
	}

	// 2.학생 성적 출력(총점 , 평균)
	public void studentScorePrint() {
		double[] totalAverage = sc.studentScorePrint();
		System.out.printf("학생성적총점: %d \n", (int) totalAverage[0]);
		System.out.printf("학생성적평균: %.2f \n", totalAverage[1]);
	}

	// 3.학생 합격 출력
	public void studentPassPrint() {
		String[] passArr = sc.studentPassPrint();
		for (String string : passArr) {
			System.out.printf("%s \n", string);
		}
	}

	// 4.학생정보입력
	public void studentLoad() {
		sc.studentLoad();
	}

	// 5.학색정보검색
	public void studentFind() {
		System.out.print("검색할 학생이름 >>");
		String name = scan.nextLine();
		List<Student> findStudents = sc.studentFind(name);
		if (findStudents.size() <= 0) {
			System.out.printf("%s님은 찾을수없음 \n",name);
			return;
		}
		for (Student student : findStudents) {
			System.out.printf("%s\n", student);
		}
	}
}
