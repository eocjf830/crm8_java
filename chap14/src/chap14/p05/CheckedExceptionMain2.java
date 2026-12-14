package chap14.p05;

public class CheckedExceptionMain2 {

	public static void main(String[] args) {
		//ClassNotFoundException : 해당되는 클래스를 못 찾으면 예외발생
		try {
			Class classobj = Class.forName("java.lang.kdc");
		} catch (ClassNotFoundException e) {
			System.out.println("매우 잘 처리되습니다.");
		}
		
		System.out.println("The end!");

	}

}
