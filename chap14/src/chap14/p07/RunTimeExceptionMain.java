package chap14.p07;

public class RunTimeExceptionMain {

	public static void main(String[] args) {
		// RunTimeException : 컴파일할때에는 에러가 발생하지 않음.
		// 실행할때 예외가 발생함.
		// 형변환 예외처리
		// 부 = 부 (자기자신 = 자기자신객체)
		
		
		try {
			//부모는 자식을 받는다. (업캐스팅)
			A a = new B();
			// 자식 = 부모 ( O, X)
			B b = (B)a;
			System.out.println("형변환이 성공했습니다.");
		} catch (ClassCastException e) {
			System.out.println("형변환 예외발생");
		} catch (Exception e) {
			System.out.println("예외발생 \n");
		}
		System.out.println("The end!");
		}
				
	 }

			
		
			
		

