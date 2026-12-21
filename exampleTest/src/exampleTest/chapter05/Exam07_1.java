package exampleTest.chapter05;

public class Exam07_1 {

	public static void main(String[] args) {

		int[] lottoArray = new int[6];
		int number = 0;
		for (int i = 0; i < 6; i++) {
			while (true) {
				number = (int) (Math.random() * (45 - 1 + 1) + 1);
				boolean findflag = false;
				for (int j = 0; j < lottoArray.length; j++) {

					if (number == lottoArray[j]) {
						findflag = true;
						break;
					}

				}
				if (findflag == false) {
					break;
				}

			}
				lottoArray[i] = number;
			// 출력
		}
		for (int i = 0; i < lottoArray.length; i++) {
			System.out.printf("%-4d", lottoArray[i]);
		}
		System.out.println("THE END");

	}
}