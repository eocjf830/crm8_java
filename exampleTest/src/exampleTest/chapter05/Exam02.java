package exampleTest.chapter05;

public class Exam02 {

	public static void main(String[] args) {
		int[] arr = new int[10];

		// 1부터 10까지의 값을 역순(10 -> 1)으로 배열 인덱스에 저장
		for (int i = 0; i < arr.length; i++) {
			arr[i] = arr.length - i;
		}

		// 배열의 값 출력
		for (int i = 0; i < arr.length; i++) {
			System.out.print(arr[i] + " ");
		}
		System.out.println("The end");
	
	}

}
