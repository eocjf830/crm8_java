package exampleTest.chapter03;

import java.util.Scanner;

public class Exam04 {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		
		System.out.print("파연산자입력1:");
		int num1 = Integer.parseInt(scan.nextLine());
		System.out.print("파연산자입력2:");
		int num2 = Integer.parseInt(scan.nextLine());
		System.out.print("연산기호(+,-,/,*,%):");
		char operator = scan.nextLine().charAt(0);
		
		if (!(num1 >= 0 && num2 >= 0)) {
			System.out.println("두수가 모두 양수이어야지만 계산합니다. 죄송합니다. 종료");
			return;
		}
		
		switch (operator) {
		case '+': {
			System.out.printf("%d + %d = %d \n",num1,num2,num1 + num2);
			break;
		}case '-': {
			System.out.printf("%d - %d = %d \n",num1,num2,num1 - num2);
			break;
		}case '/': {
			System.out.printf("%d / %d = %d \n",num1,num2,num1 / num2);
			break;
		}case '*': {
			System.out.printf("%d * %d = %d \n",num1,num2,num1 * num2);
			break;
		}case '%': {
			System.out.printf("%d %% %d = %d \n",num1,num2,num1 % num2);
			break;
		}
		default:
			break;
		}
		System.out.println("The end");
	}
	

}
