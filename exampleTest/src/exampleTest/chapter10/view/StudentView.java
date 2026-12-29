package exampleTest.chapter10.view;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

import exampleTest.chapter10.Controller.StudentController;
import exampleTest.chapter10.modle.Student;

public class StudentView {
	private StudentController sc;
	private Scanner scan;

	public StudentView() {
		this.sc = new StudentController();
		this.scan = new Scanner(System.in);
	}

	public void StudentMenu() {
		boolean exitFlag = false;
		while (!exitFlag) {
			System.out.println("\n******* 학생 성적 관리 메뉴 *******");
			System.out.println("1. 학생 성적 추가");
			System.out.println("2. 전체 학생 성적 출력");
			System.out.println("3. 학생 성적 검색");
			System.out.println("4. 학생 성적 삭제");
			System.out.println("5. 학생 성적 수정");
			System.out.println("6. 총점 내림차순 정렬 및 석차 부여");
			System.out.println("7. 사용자입력");
			System.out.println("8. 번호순정렬");
			System.out.println("9. 종료");
			System.out.print("메뉴 번호 선택 >> ");

			int no = 0;
      try {
          no = Integer.parseInt(scan.nextLine());
      } catch (NumberFormatException e) {
          System.out.println("숫자만 입력해 주세요.");
          continue;
      }
			switch (no) {
			case 1:
				System.out.println("1. 학생 성적 추가");
				insertStudent();

				break;
			case 2:
				System.out.println("2. 전체 학생 성적 출력");
				printStudent();

				break;
			case 3:
				System.out.println("3. 특정 학생 검색");
				searchStudent();

				break;
			case 4:
				System.out.println("4. 특정 학생 삭제");
				deleteStudent();

				break;
			case 5:
				System.out.println("5. 특정 학생 정보 수정");
				updateStudent();

				break;
			case 6:
				System.out.println("6. 총점 내림차순 정렬 및 석차 부여");
				totalRankSortStudent();

				break;
			case 7:
				System.out.println("7. 사용자입력");
				menualInputStudent();

				break;
			case 8:
				System.out.println("8. 사용자입력");
				sortsStudent();

				break;
			case 9:
				exitFlag = true;
				System.out.println("화면종료");

				break;

			default:
				break;
			}
		}
	}

	// 1.학생 성적추가
	private void insertStudent() {
		String name = randomlName();
		int id = (int) (Math.random() * (100 - 1 + 1) + 1);
		int kor = (int) (Math.random() * (100 - 40 + 1) + 40);
		int eng = (int) (Math.random() * (100 - 40 + 1) + 40);
		int math = (int) (Math.random() * (100 - 40 + 1) + 40);
		String message = sc.insertStudent(name, id, kor, eng, math);
		System.out.println(message);

	}

	// 2.전체 학생 목록 출력
	private void printStudent() {
		List<Student> ls = sc.printStudent();
		if (ls.size() <= 0) {
			System.out.println("보여줄 학생정보가 없습니다.");
			return;
		}
		for (Student student : ls) {
			System.out.println(student);
		}

	}

	// 3.특정 학생 검색
	private void searchStudent() {
		System.out.println("이름:");
		int id = Integer.parseInt(scan.nextLine());
		String name = scan.nextLine();
		System.out.println("번호:");
		Student student = sc.searchStudent(id, name);
		System.out.println(student);

	}

	// 4.특정 학생 삭제
	private void deleteStudent() {
		System.out.println("이름:");
		int id = Integer.parseInt(scan.nextLine());
		System.out.println("번호:");
		String name = scan.nextLine();
		String message = sc.deleteStudent(id, name);
		System.out.println(message);

	}

	// 5.특정 학생 정보 수정
	private void updateStudent() {
		System.out.println("이름:");
		String name = scan.nextLine();
		System.out.println("번호:");
		int id = Integer.parseInt(scan.nextLine());
		System.out.println("국어:");
		int kor = Integer.parseInt(scan.nextLine());
		System.out.println("영어:");
		int eng = Integer.parseInt(scan.nextLine());
		System.out.println("수학:");
		int math = Integer.parseInt(scan.nextLine());
		String message = sc.updateStudent(id, name, kor, eng, math);
		System.out.println(message);

	}

	// 6. 총점 내림차순 정렬 및 석차 부여
	private void totalRankSortStudent() {
		List<Student> ls = sc.totalRankSortStudent();
		if (ls == null) {
			System.out.println("정렬할 객체가 없습니다.");
			return;
		}
		for (Student student : ls) {
			System.out.println(student);
		}
	}

	// 7. 사용자직접입력
	private void menualInputStudent() {
		System.out.println("이름:");
		String name = scan.nextLine();
		System.out.println("번호:");
		int id = Integer.parseInt(scan.nextLine());
		System.out.println("국어:");
		int kor = Integer.parseInt(scan.nextLine());
		System.out.println("영어:");
		int eng = Integer.parseInt(scan.nextLine());
		System.out.println("수학:");
		int math = Integer.parseInt(scan.nextLine());
		String message = sc.insertStudent(name, id, kor, math, eng);
		System.out.println(message);

	}

	// 8. 번호순정렬
	private void sortsStudent() {
		List<Student> ls = sc.sortsStudent();
		for (Student student : ls) {
			System.out.println(student);
		}

	}

	// 랜덤으로 이름생성하기
	public String randomlName() {
		// Arrays.asList : 배열을 ArrayList<String>변환
		List<String> firstName = Arrays.asList("김", "이", "박", "최", "정", "강", "조", "윤", "장", "임", "한", "오", "서", "신", "권",
		    "황", "안", "송", "류", "전", "홍", "고", "문", "양", "손", "배", "조", "백", "허", "유", "남", "심", "노", "정", "하", "곽", "성",
		    "차", "주", "우", "구", "신", "임", "나", "전", "민", "유", "진", "지", "엄", "채", "원", "천", "방", "공", "강", "현", "함", "변",
		    "염", "양", "변", "여", "추", "노", "도", "소", "신", "석", "선", "설", "마", "길", "주", "연", "방", "위", "표", "명", "기", "반",
		    "왕", "금", "옥", "육", "인", "맹", "제", "모", "장", "남", "탁", "국", "여", "진", "어", "은", "편", "구", "용");

		List<String> secondName = Arrays.asList("가", "강", "건", "경", "고", "관", "광", "구", "규", "근", "기", "길", "나", "남", "노",
		    "누", "다", "단", "달", "담", "대", "덕", "도", "동", "두", "라", "래", "로", "루", "리", "마", "만", "명", "무", "문", "미", "민",
		    "바", "박", "백", "범", "별", "병", "보", "빛", "사", "산", "상", "새", "서", "석", "선", "설", "섭", "성", "세", "소", "솔", "수",
		    "숙", "순", "숭", "슬", "승", "시", "신", "아", "안", "애", "엄", "여", "연", "영", "예", "오", "옥", "완", "요", "용", "우", "원",
		    "월", "위", "유", "윤", "율", "으", "은", "의", "이", "익", "인", "일", "잎", "자", "잔", "장", "재", "전", "정", "제", "조", "종",
		    "주", "준", "중", "지", "진", "찬", "창", "채", "천", "철", "초", "춘", "충", "치", "탐", "태", "택", "판", "하", "한", "해", "혁",
		    "현", "형", "혜", "호", "홍", "화", "환", "회", "효", "훈", "휘", "희", "운", "모", "배", "부", "림", "봉", "혼", "황", "량", "린",
		    "을", "비", "솜", "공", "면", "탁", "온", "디", "항", "후", "려", "균", "묵", "송", "욱", "휴", "언", "령", "섬", "들", "견", "추",
		    "걸", "삼", "열", "웅", "분", "변", "양", "출", "타", "흥", "겸", "곤", "번", "식", "란", "더", "손", "술", "훔", "반", "빈", "실",
		    "직", "흠", "흔", "악", "람", "뜸", "권", "복", "심", "헌", "엽", "학", "개", "롱", "평", "늘", "늬", "랑", "얀", "향", "울", "련");
		// Collections.shuffle 랜덤으로 순서를 섞어주는 함수
		Collections.shuffle(firstName);
		Collections.shuffle(secondName);
		return firstName.get(0) + secondName.get(0) + secondName.get(1);
	}

}
