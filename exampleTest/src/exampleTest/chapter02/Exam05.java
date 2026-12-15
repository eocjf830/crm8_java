package exampleTest.chapter02;

import java.util.Scanner;

public class Exam05 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		try {			
			System.out.print("이름 : ");
			String name = sc.nextLine();
			
			System.out.print("학년(숫자만) : ");
			int grade = sc.nextInt();
			
			System.out.print("반(숫자만) : ");
			String classRoom = sc.next();
			
			System.out.print("번호(숫자만) : ");
			int number = sc.nextInt();
			
			System.out.print("성별(M/F) : ");
			String gender = sc.next();
			
			System.out.print("성적(소수점 아래 둘째자리까지) : ");
			String score = sc.next();
			
			String genderStr = gender.equals("M") ? "남학생" : "여학생";
			
			System.out.printf("%d학년 %s반 %d번 %s %s의 성적은 %s이다.%n",
					grade, classRoom, number, name, genderStr, score);
			
		} catch (Exception e) {
			System.out.println("데이터 계산이 오류입니다. 다시설정해주세요.!");
		}
		
		//종료
		sc.close();
		System.out.println("The end!");
		
		
		 
		 
		 
		
		
	  
	  
	  

	}

}
