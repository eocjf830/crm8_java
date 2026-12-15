package exampleTest.chapter02;

import java.util.Scanner;

public class Exam08 {

	public static void main(String[] args) {
		
		Scanner scan = new Scanner(System.in);
		System.out.printf("주민번호를 형식에 맞게(- 포함) 입력해 주세요. : ");
		String pno = scan.nextLine();
				


		try {
			
			if (pno.charAt(7) == '1' || pno.charAt(7) == '3') {
				System.out.printf("남자");
			} else if (pno.charAt(7) == '2' || pno.charAt(7) == '4') {
				System.out.printf("여자");
			} else {
				System.out.printf("잘못 입력하셨습니다.");
			}
		} catch (StringIndexOutOfBoundsException e) {
			System.out.printf("주민번호를 형식에 맞게(- 포함) 입력해 주세요.");
		} catch (Exception e) {
			System.out.printf("입력 처리 중 오류가 발생했습니다.");
			
		}	finally {
			scan.close();
			
		}


	}

}
