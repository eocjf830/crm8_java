package chap13.p14;

public class A2 {
	//멤변
	private C c = new C() {
		
		@Override
		public void bcd() {
			System.out.printf("오버라이딩된 bcd() 2실행 \n");
			
		}
	};
	
	//생성자
	//멤함
	public  void abc() {
		c.bcd();
	}
	
	//이너클래스
	

}
