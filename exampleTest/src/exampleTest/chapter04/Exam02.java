package exampleTest.chapter04;

import java.util.Scanner;

public class Exam02 {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		int num = 0;

		try {
			System.out.print("1 이상의 숫자를 입력하세요 : ");
			num = Integer.parseInt(scan.nextLine().trim());

			if (num >= 1) {
				for (int i = num; i >= 1; i--) {
					System.out.print(i + " ");
				}
				System.out.println();
			} else {
				System.out.println("1 이상의 숫자를 입력해주세요.");
			}
		} catch (NumberFormatException e) {
			System.out.println("올바른 정수만 입력해주세요.");
		} finally {
			scan.close();
		}
	}
}

	


