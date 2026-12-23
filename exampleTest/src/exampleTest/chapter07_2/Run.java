package exampleTest.chapter07_2;

import exampleTest.chater07_2.view.StudentView;

public class Run {
	public static final int CUT_LINE = 60;

	public static void main(String[] args) { 
		StudentView sv = new StudentView();
		sv.studentMenu();
		System.out.println("프로그램종료되었습니다.");

	}

}
