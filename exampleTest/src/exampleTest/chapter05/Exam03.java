package exampleTest.chapter05;

import java.util.Scanner;

public class Exam03 {

	public static void main(String[] args) {
		
		Scanner scan = new Scanner(System.in);
		int size = 0;

		try {
			System.out.print("양의 정수 : ");
			size = Integer.parseInt(scan.nextLine().trim());

			if (size < 1) {
				System.out.println("양의 정수(1 이상)를 입력해주세요.");
				return;
			}

			// 입력받은 양의 정수만큼 배열 크기 할당
			int[] arr = new int[size];

			// 1부터 입력받은 값(size)까지 배열에 초기화
			for (int i = 0; i < arr.length; i++) {
				arr[i] = i + 1;
			}

			// 배열 값 출력
			for (int i = 0; i < arr.length; i++) {
				System.out.print(arr[i] + " ");
			}
			System.out.println();

		} catch (NumberFormatException e) {
			System.out.println("올바른 정수만 입력해주세요.");
		}
	}

}
