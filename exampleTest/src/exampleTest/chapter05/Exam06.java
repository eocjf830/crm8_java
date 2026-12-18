package exampleTest.chapter05;

public class Exam06 {

	public static void main(String[] args) {
		//1. 10개 정수형배열생성
		int[] array = new int[10];

		// 2. 1~10 사이의 난수저장
		for (int i = 0; i < array.length; i++) {
			array[i] = (int) (Math.random() * 10) + 1;
		}

		// 최대값, 최소값을 배열의 첫 번째 요소로 초기화
		// 배열 전체 출력 및 최대값/최소값 갱신
		int max = Integer.MIN_VALUE;
		int min = Integer.MAX_VALUE;
		
		for (int i = 0; i < array.length; i++) {
			System.out.print(array[i] + " ");
			if (array[i] > max) {
				max = array[i];
			}
			if (array[i] < min) {
				min = array[i];
			}
		}

		System.out.printf("최대값 : %4d \n", max);
		System.out.printf("최소값 : %4d \n", min);
		System.out.println();
	}

}
