package exampleTest.chapter04;

import java.util.Scanner;

public class Exam05 {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		int num = 0;

		// 무한루프
		while (true) {
			try {
				System.out.print("정수 입력 : ");
				num = Integer.parseInt(scan.nextLine());

			} catch (Exception e) {
				System.out.println("숫자패턴이 아닙니다.");
				continue;
			}

			if (num >= 1) {
				break;
			}

			System.out.println("올바른값을 입력해주세요.");

		}
		
		for (int i = num; i > 0; i--) {
			
			for (int j = 0; j < i; j++) {
				System.out.print('*');

			}
			System.out.println();
		}

		System.out.println("The end");

	}
}
