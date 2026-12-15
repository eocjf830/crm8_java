package exampleTest.chapter02;

import java.util.InputMismatchException;
import java.util.Scanner;


public class Exam06 {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		
		try {
			System.out.print("나이 : ");
			int age = Integer.parseInt(scan.nextLine());
			
			if (age <= 13) {
				System.out.println("어린이");
			} else if (age <= 19) {
				System.out.println("청소년");
			} else {
				System.out.println("성인");
			}
			
		 } catch (InputMismatchException e) {
			System.out.println("숫자만 입력해주세요!");
			
		} finally {
			if (scan != null ) {
				scan.close();
				
			}
		}
		
		//종료
		System.out.println("The end!");
	}

}
