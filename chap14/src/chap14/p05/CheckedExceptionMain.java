package chap14.p05;

public class CheckedExceptionMain {

	public static void main(String[] args) {
		// Checked Exception
		System.out.println("출력1");
		try {
			Thread.sleep(3000);
		} catch (InterruptedException e) {
			System.out.println("1초동안 인터럽트문제가 발생하였습니다.");
		}
		System.out.println("출력2");
		

	}

}
