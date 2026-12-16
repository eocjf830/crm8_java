package chap15.p13;

import java.awt.Toolkit;

public class SoundThread implements Runnable {
	
	@Override
	public void run() {
		for (int i = 0; i < 5; i++) {
			Toolkit.getDefaultToolkit().beep();
			try {
				Thread.sleep(1000);
			} catch (InterruptedException e) {
				System.out.println("인터럽트예외처리");
			}
		}
		System.out.println("SoundThread 스레드종료");
	}

}
