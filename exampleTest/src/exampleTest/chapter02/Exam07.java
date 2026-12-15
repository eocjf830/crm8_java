package exampleTest.chapter02;

import java.util.Scanner;

public class Exam07 {

	public static void main(String[] args) {
	// 멤변(정적멤버상수 : 명시적초기값)
		Scanner scan = new Scanner(System.in);
		
		try {
			
			System.out.print("국어: ");
			int kor = scan.nextInt();
			System.out.print("영어: ");
			int eng = scan.nextInt();
			System.out.print("수학: ");
			int math = scan.nextInt();
			
			int sum = kor + eng + math;
			double avg = sum/3.0;
			
			System.out.printf("합계 : %d \n",+ sum);
			System.out.printf("평균 : %.1f \n",+ avg);
			
			if (kor >= 40 && eng >= 40 && math >= 40 && avg >= 60.0) {
				System.out.println("합격 \n");
			} else {
				System.out.println("불합격 \n");
			}
		} catch (Exception e) {
			System.out.println("숫자 입력해주세요.!");
		} finally {
			scan.close();
		}
		
		 
	}

}
