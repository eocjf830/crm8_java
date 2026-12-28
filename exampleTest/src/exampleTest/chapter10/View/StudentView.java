package exampleTest.chapter10.View;

import java.util.List;
import java.util.Scanner;

import exampleTest.chapter10.Controller.StudentController;
import exampleTest.chapter10.Model.Student;

public class StudentView {

	private Scanner scan = new Scanner(System.in);
	private StudentController stu = new StudentController();

	public void mainMenu() {
		while (true) {
			System.out.println("\n --학생 성적 관리 메뉴-- ");
			System.out.println("1. 학생 성적 추가");
			System.out.println("2. 전체 학생 성적 출력");
			System.out.println("3. 학생 성적 검색");
			System.out.println("4. 학생 성적 삭제");
			System.out.println("5. 학생 성적 수정");
			System.out.println("6. 총점 내림차순 정렬 및 석차 부여");
			System.out.println("7. 종료");
			System.out.print("메뉴 번호 선택 >> ");

			int menu = 0;
			try {
				menu = Integer.parseInt(scan.nextLine());
			} catch (NumberFormatException e) {
				System.out.println("숫자만 입력해 주세요.");
				continue;
			}

			switch (menu) {
			case 1:
				System.out.printf("1.학생 성적 추가 \n");
				addStudent();
				break;
			case 2:
				System.out.printf("2. 전체 학생 성적 출력 \n");
				printAll();
				break;
			case 3:
				System.out.printf("3. 학생 성적 검색 \n");
				searchStudent();
				break;
			case 4:
				System.out.printf("4. 학생 성적 삭제 \n");
				removeStudent();
				break;
			case 5:
				System.out.printf("5. 학생 성적 수정 \n");
				updateStudent();
				break;
			case 6:
				System.out.printf("6.총점 내림차순 정렬 및 석차 부여 \n");
				sortByTotalDesc();
				break;
			case 7:
				System.out.printf("7.종료 \n");
				return;
			default:
				System.out.println("잘못 입력하셨습니다. 다시 선택해 주세요.");
			}
		}
	}
	//1. 학생 성적추가
	public void addStudent() {
		System.out.println("****** 학생 성적 추가 ******");
		System.out.print("이름 : ");
		String name = scan.nextLine();
		System.out.print("번호 : ");
		int id = Integer.parseInt(scan.nextLine());
		System.out.print("국어 점수 : ");
		int kor = Integer.parseInt(scan.nextLine());
		System.out.print("영어 점수 : ");
		int eng = Integer.parseInt(scan.nextLine());
		System.out.print("수학 점수 : ");
		int math = Integer.parseInt(scan.nextLine());

		int result = stu.addStudent(new Student(name, id, kor, eng, math));
		if (result > 0) {
			System.out.println("학생 정보가 추가되었습니다.");
		}
	}
	//2. 전체 학생 성적 출력
	public void printAll() {
		System.out.println("****** 전체 학생 성적 출력 ******");
		List<Student> list = stu.printAll();
		if (list.isEmpty()) {
			System.out.println("등록된 학생 정보가 없습니다.");
		} else {
			for (Student s : list) {
				System.out.println(s);
			}
		}
	}
	//3. 학생 성적 검색
	public void searchStudent() {
		System.out.println("****** 학생 성적 검색 ******");
		System.out.print("검색할 학생 이름 : ");
		String name = scan.nextLine();

		Student s = stu.searchStudent(name);
		if (s == null) {
			System.out.println("해당 이름의 학생이 없습니다.");
		} else {
			System.out.println(s);
		}
	}
	//4. 학생 성적 삭제
	public void removeStudent() {
		System.out.println("****** 학생 성적 삭제 ******");
		System.out.print("삭제할 학생 이름 : ");
		String name = scan.nextLine();

		Student s = stu.removeStudent(name);
		if (s == null) {
			System.out.println("삭제할 학생이 없습니다.");
		} else {
			System.out.println(s.getName() + " 학생의 정보가 삭제되었습니다.");
		}
	}
	//5. 학생 성적 수정
	public void updateStudent() {
		System.out.println("****** 학생 성적 수정 ******");
		System.out.print("수정할 학생 이름 : ");
		String targetName = scan.nextLine();

		if (stu.searchStudent(targetName) == null) {
			System.out.println("수정할 학생이 없습니다.");
			return;
		}

		System.out.printf("%s : ");
		String name = scan.nextLine();
		System.out.printf("%d : ");
		int id = Integer.parseInt(scan.nextLine());
		System.out.printf("%d : ");
		int kor = Integer.parseInt(scan.nextLine());
		System.out.printf("%d : ");
		int eng = Integer.parseInt(scan.nextLine());
		System.out.printf("%d : ");
		int math = Integer.parseInt(scan.nextLine());

		Student updated = stu.updateStudent(targetName, new Student(name, id, kor, eng, math));
		if (updated != null) {
			System.out.println(targetName + " 학생의 성적이 수정되었습니다.");
		}
	}
	//총점 내림차순 정렬 및 석차 부여
	public void sortByTotalDesc() {
		System.out.println("****** 총점 내림차순 정렬 및 석차 부여 ******");
		int result = stu.sortByTotalDesc();
		if (result > 0) {
			System.out.println("정렬 및 석차 부여가 완료되었습니다.");
			printAll();
		} else {
			System.out.println("정렬할 학생 데이터가 없습니다.");
		}
	}
}
