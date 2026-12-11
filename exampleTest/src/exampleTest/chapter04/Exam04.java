package exampleTest.chapter04;

import java.util.Scanner;

public class Exam04 {

	public static void main(String[] args) {
		// 영어문자열값을키보드로입력받아문자에서앞에서세개를출력하세요
		// 문자열 : apple
		Scanner scan = new Scanner(System.in);
		
		System.out.print("- 문자열 :");
		String strData = scan.nextLine();
		
		System.out.printf("첫번째문자 : %c \n", strData.charAt(0));
		System.out.printf("두번째문자 : %c \n", strData.charAt(1));
		System.out.printf("세번째문자 : %c \n", strData.charAt(2));
		
		for (int i = 0; i < strData.length(); i++) {
			if (i >= 3) {
				break;
			}
			System.out.printf("%d번째문자 : %c \n",i+1, strData.charAt(i));
			
		}
		
	}

}
