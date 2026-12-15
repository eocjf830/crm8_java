package chap15.p24;

public class PriorityMain {

	public static void main(String[] args) {
		// 스레드 동시에 10개만들기
		// 누가 먼저 종료되는지 확인
		for (int i = 0; i < 10; i++) {
			myThread myThread = new myThread();
			myThread.setName("스레드"+i);
			if (i == 9) {
				myThread.setPriority(Thread.MAX_PRIORITY);
			}
			myThread.start();
		}

		System.out.println("The end = 메인스레드 종료");
	}

}
