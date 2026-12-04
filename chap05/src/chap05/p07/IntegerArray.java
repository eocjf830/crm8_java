package chap05.p07;

public class IntegerArray {

	public static void main(String[] args) {
		// 정수형 배열객체타입을 선언한다.
		int num = 10;
		int[] intArray = new int[3];
		//0번 10, 1번 20, 2번 30 입력
		for (int i = 0; i < intArray.length; i++) {
			intArray[i] = 20*(i+2);
		}
		
		//0 ~ 2번지
		for (int i = 0; i < intArray.length; i++) {
			System.out.printf("int[%d]= %d \n",i, intArray[i]);
			
		}
		
		

	}

}
