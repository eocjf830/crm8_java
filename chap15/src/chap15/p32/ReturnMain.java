package chap15.p32;

public class ReturnMain {

	public static void main(String[] args) {
		// return 무엇일까?
		// 1. 함수를 시작하고 돌아가라 끝났다 의미인데 돌려주는값도 있음(9가지타입 + void)
		// 2. 함수안 에서만 사용한다.
		// 3. 함수실행할려면 누군가가 그함수를 불러줘야된다.
		// 4. main() jvm 불러준다.
//		int num = 1; // <- 변수값
//		System.out.println(num++);
//		System.out.println(num++);
//		System.out.println(num++);
//		if (num > 3) {
//			return; // 밑에있는함수가 끝남
//		}
//		System.out.println(num++);
//		System.out.println(num++);
//		System.out.println(num++);
//		System.out.println(num++);

		System.out.println(1);
		System.out.println(2);
		int num = sum(10);
//		System.out.printf("sumValue = %d \n", sumValue);
	}
	
	public static int sum(int num) {
		int sumValue = 0;
		for (int i = 0; i < num; i++) {
			if (i == 5) {
				return -1;
				
			}
			sumValue = sumValue + i;
		}
		return 0;
	}

}
