package exampleTest.chapter02;

import java.util.Scanner;

public class Exam01 {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		System.out.printf("정수: ");
		String data = scan.nextLine();
		int number = Integer.parseInt(data);
		
		if (number > 0) {
			System.out.println("양수다");
		} else {
			System.out.println("양수가 아니다.");
		}
		
	
	
		//종료
		scan.close();
		System.out.println("The end!");
	}

}
