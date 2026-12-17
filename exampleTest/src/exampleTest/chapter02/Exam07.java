package exampleTest.chapter02;

import java.util.Scanner;

public class Exam07 {

	public static void main(String[] args) {
	// 멤변(정적멤버상수 : 명시적초기값)
		Scanner scan = new Scanner(System.in);
		int kor = 0, eng = 0, math = 0;
		
		try {
			
			System.out.print("국어: ");
			kor = Integer.parseInt(scan.nextLine());
			System.out.print("영어: ");
			eng = Integer.parseInt(scan.nextLine());
			System.out.print("수학: ");
			math = Integer.parseInt(scan.nextLine());
			
			int sum = kor + eng + math;
			double avg = sum/3.0;
			
			System.out.printf("합계 : %d \n",+ sum);
			System.out.printf("평균 : %.1f \n",+ avg);
			
			if ((kor >= 0 && kor<= 100)&& (eng >= 0 && eng <= 100)&& (math >= 0 && math <= 100)) {
				System.out.println("불합격 \n");
			} else {
				System.out.println("합격 \n");
			}
		} catch (Exception e) {
			System.out.println("숫자 입력해주세요.!");
		} finally {
			scan.close();
		}
		
		 
	}

}
