package exampleTest.chapter05;

public class Exam05 {

	public static void main(String[] args) {
		int[] arr = new int[10];

		// 1 ~ 10 사이의 난수 발생 및 배열 초기화
		for (int i = 0; i < arr.length; i++) {
			arr[i] = (int) (Math.random() * 10) + 1;
		}

		// 배열 전체 값 출력
		for (int i = 0; i < arr.length; i++) {
			System.out.print(arr[i] + " ");
		}
		System.out.println("The end");
	}

}
