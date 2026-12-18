package exampleTest.chapter05;

public class Exam01 {

	public static void main(String[] args) {
	//1.배연선언 사이즈 : 10
		int[] intArray = new int[10];
		
		//2.반복문을 이용해서 1 ~ 10까지 입력요청
		for (int i = 0; i < intArray.length; i++) {
			intArray[i] = i + 1; 
		}
		
		//3.반복문을 이용해서 배열내용을 출력하시오.
		for (int i = 0; i < intArray.length; i++) {
			System.out.printf("intArray[%d] = %d \n", i, intArray[i]);
			
		}
		System.out.println("The end");

	}

}
