package chap15.p13;

//1.Runnable 인터페이스를 구현받는다.
public class BeepThread implements Runnable {
	
	//2.오버라이딩을 진행한다.(main함수 == run함수)
	@Override
	public void run() {
		for (int i = 0; i < 5; i++) {
			System.out.printf("땡 \n");
			try {
				Thread.sleep(1000);
			} catch (InterruptedException e) {
				System.out.println("인터럽트예외처리");
			}
			
		}
		System.out.println("BeepThread 스레드종료");
	}
}
