package exampleTest.chapter02;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Exam09 {

	public static void main(String[] args) {
		
		Scanner scan = new Scanner(System.in);
	

    try {
        System.out.print("입력1 : ");
        int num1 = scan.nextInt();

        System.out.print("입력2 : ");
        int num2 = scan.nextInt();

        System.out.print("입력3 : ");
        int num3 = scan.nextInt();

        boolean num = (num1 == num2) && (num2 == num3);
        System.out.printf("%b%n", num);
    } catch (InputMismatchException e) {
        System.out.println("정수만 입력해 주세요!");
    } finally {
        scan.close();
    }

	}

}
