package chap13.p14;

public class A1 {
	private C c = new B();
	
	public  void abc() {
		c.bcd();
	}
	
	class B implements C {

		@Override
		public void bcd() {
			System.out.printf("오버라이딩된 bcd() 1실행\n");
			
		}
		
	}

}
