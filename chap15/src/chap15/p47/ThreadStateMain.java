package chap15.p47;

public class ThreadStateMain {

	public static void main(String[] args) {
		// 1.스레드상태를 점검하는 변수를 선언한다.
		// Enum : 상수값을 클래스화 시킨것이다.
		Thread.State state;

		// 2. 스레드객체를 생성(3번방식) 익명이너클래스 : 부 = 자
		Runnable run1 = new Runnable() {

			@Override
			public void run() {
				for (long i = 0; i < 1_000_000_000_000L; i++) {

				}
			}
		};
		Thread thread = new Thread(run1);

		// 3. new 상태를 출력 or 점검한다.
		state = thread.getState();
		System.out.printf("현재 Thread 상태 : %s \n", state);

		// 4. 스레드를 start()상태를 출력한다.
		thread.start();
		state = thread.getState();
		System.out.printf("현재 Thread 상태 : %s \n", state);

		// 5. thread.join() -> Terminated 상태로 끝남.
		try {
			thread.join();
			state = thread.getState();
			System.out.printf("현재 Thread 상태 : %s \n", state);
		} catch (InterruptedException e) {
		}

	}

}
