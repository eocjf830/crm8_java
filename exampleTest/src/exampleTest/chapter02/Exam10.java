package exampleTest.chapter02;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Exam10 {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);

		try {
			System.out.printf("A사원의 연봉 : ");
			int salA = scan.nextInt();

			System.out.printf("B사원의 연봉 : ");
			int salB = scan.nextInt();

			System.out.printf("C사원의 연봉 : ");
			int salC = scan.nextInt();

			double totalA = salA + (salA * 0.4);
			double totalB = salB;
			double totalC = salC + (salC * 0.15);

			System.out.printf("A 사원 연봉/연봉+a : %d/%s \n", salA, totalA);
			if (totalA >= 3000) {
				System.out.printf("3000 이상 \n");
			} else {
				System.out.printf("3000 미만 \n");
			}

			System.out.printf("B 사원 연봉/연봉+a : %d/%s%n", salB, totalB);
			if (totalB >= 3000) {
				System.out.printf("3000 이상 \n");
			} else {
				System.out.printf("3000 미만 \n");
			}

			System.out.printf("C 사원 연봉/연봉+a : %d/%s%n", salC, totalC);
			if (totalC >= 3000) {
				System.out.printf("3000 이상 \n");
			} else {
				System.out.printf("3000 미만 \n");
			}

		} catch (InputMismatchException e) {
			System.out.printf("정수만 입력해 주세요.");
		} catch (Exception e) {
			System.out.printf("입력 처리 중 오류가 발생했습니다.");
		} finally {
			scan.close();
		}

	}

	}


