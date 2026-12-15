package exampleTest.chapter03;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Exam01 {

	public static void main(String[] args) {

		Scanner scan = new Scanner(System.in);

		try {
			System.out.printf("1. 입력 \n");
			System.out.printf("2. 수정 \n");
			System.out.printf("3. 조회 \n");
			System.out.printf("4. 삭제 \n");
			System.out.printf("7. 종료 \n");
			System.out.printf("메뉴 번호를 입력하세요 : ");
			int menu = scan.nextInt();

			switch (menu) {
				case 1:
					System.out.printf("입력 메뉴입니다. \n");
					break;
				case 2:
					System.out.printf("수정 메뉴입니다. \n");
					break;
				case 3:
					System.out.printf("조회 메뉴입니다. \n");
					break;
				case 4:
					System.out.printf("삭제 메뉴입니다. \n");
					break;
				case 7:
					System.out.printf("프로그램이 종료됩니다. \n");
					break;
				default:
					System.out.printf("잘못 입력하셨습니다. \n");
					break;
			}
		} catch (InputMismatchException e) {
			System.out.printf("정수만 입력해 주세요. \n");
		} catch (Exception e) {
			System.out.printf("입력 처리 중 오류가 발생했습니다. \n");
		} finally {
			scan.close();
		}

	}

}