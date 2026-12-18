package exampleTest.chapter05;

import java.util.Scanner;

public class Exam04 {

	public static void main(String[] args) {
		String[] days = {"월", "화", "수", "목", "금", "토", "일"};
		Scanner scan = new Scanner(System.in);
		

		try {
			System.out.print("0 ~ 6 사이의 숫자 입력 : ");
			int index = Integer.parseInt(scan.nextLine().trim());

			if (index >= 0 && index < days.length) {
				System.out.println(days[index]);
			} else {
				System.out.println("잘못 입력하셨습니다.");
			}
		} catch (NumberFormatException e) {
			System.out.println("올바른 정수만 입력해주세요.");
		}
	}

}
