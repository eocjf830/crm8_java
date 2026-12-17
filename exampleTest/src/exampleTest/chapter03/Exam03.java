package exampleTest.chapter03;

import java.util.Scanner;

public class Exam03 {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		System.out.println("점수를 입력하세요 (0 ~ 100) : ");
		String data = scan.nextLine();
		
		try {
			int scre = Integer.parseInt(data);
			if (scre  < 0 || scre > 100) {
				System.out.println("점수를 올바르게 입력해주세요");
			} else if (scre >= 90) {
				System.out.println("A");
			} else if (scre >= 80) {
				System.out.println("B");
			} else if (scre >= 70) {
				System.out.println("C");
			} else {
				System.out.println("F");
			} 
			
		} catch (NumberFormatException e) {
			System.out.printf("숫자만 입력해주세요. (입력값: %s \n", data + ")");
		}catch (Exception e) {
			System.out.println("네 맞아요! 빙고~");
		}finally {
			scan.close();
			
		}
		
	 }
 
}
		
		

	


