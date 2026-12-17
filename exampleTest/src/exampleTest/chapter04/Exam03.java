package exampleTest.chapter04;

import java.util.Scanner;

public class Exam03 {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		
		int num1 = 0;
		int num2 = 0;

		while (true) {
			try {
				System.out.print("첫 번째 숫자 : ");
				num1 = Integer.parseInt(scan.nextLine());

				System.out.print("두 번째 숫자 : ");
				num2 = Integer.parseInt(scan.nextLine());

				if (num1 >= 1 && num2 >= 1) {
					break;
				}
				System.out.println("1 이상의 숫자를 입력해주세요.");
			} catch (NumberFormatException e) {
				System.out.println("올바른 정수만 입력해주세요.");
			}
		}

		int start = Math.min(num1, num2);
		int end = Math.max(num1, num2);

		int current = start;
		while (current <= end) {
			System.out.print(current + " ");
			current++;
		}
		System.out.println();

		scan.close();
	}

		



}
