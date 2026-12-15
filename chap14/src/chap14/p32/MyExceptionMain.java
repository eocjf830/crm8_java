package chap14.p32;

public class MyExceptionMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		try {
			A a = new A(90);
			a.checkScore();
			
			a.setScore(200);
			a.checkScore();
			
			a.setScore(-10);
			a.checkScore();
			
		} catch (MinusException | OverException e) {
			System.out.printf("message : %s \n",e.getMessage());
			System.out.printf("message : %s \n",e.toString());
			e.printStackTrace();
		} catch (Exception e) {
			System.out.printf("message : %s \n",e.getMessage());
			System.out.printf("message : %s \n",e.toString());
			e.printStackTrace();
		}
		
		System.out.println("The end!");
	}

}
