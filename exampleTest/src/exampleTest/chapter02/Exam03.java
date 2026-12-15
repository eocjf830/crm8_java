package exampleTest.chapter02;

import java.util.Scanner;

public class Exam03 {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		System.out.println("정수:");
		String data = scan.nextLine();
		int number = Integer.parseInt(data);
		
		if (number  %2 == 0) {
			System.out.println("짝수다.");
		} else {
		System.out.println("홀수다.");
		}
	}
}
		
	


