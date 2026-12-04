package chap05.p19;

public class TwoDimentionArray {

	public static void main(String[] args) {
		// 이차원배열 정수형 배열 int[][] 2행 3행 배열을 객체 참조지역변수
		int[][] intArray = new int[][] {{1,2,3},{4,5,6}}; //기본값
		
		//intArray 주소값을 출력한다.
		System.out.printf("intArray 주소 = %d \n",System.identityHashCode(intArray));
		System.out.printf("intArray[0] 주소 = %d \n",System.identityHashCode(intArray[0]));
		System.out.printf("intArray[1] 주소 = %d \n",System.identityHashCode(intArray[1]));
		
		//0단 ~ 9단
		
			for (int j = 0; j < 1+1; j++) {
				System.out.printf("***%d*** \n",j);
								
				for (int i = 0; i < 2+1; i++) {
					System.out.printf("intArray[%d][%d] = %d \n",j,i,intArray[j][i]);
				}
			}
			System.out.printf("intArray.length = %d \n", intArray.length);
			System.out.printf("intArray[]0.length = %d \n", intArray[0].length);
			System.out.printf("intArray[1].length = %d \n", intArray[1].length);
	}
}
			