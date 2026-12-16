package chap15.p32;

//공유데이터 클래스
public class ShareData {
	public int data = 3;
	
	public ShareData() {
		this(3);
	}

	public ShareData(int data) {
		super();
		this.data = data;
	}
	public void plusData() {
		
			int tempData = this.data;
			//CPU 시간할당변경할 수 있도록 고의시간지연
			try {
				Thread.sleep(2000);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
			synchronized (this) {
			this.data = tempData + 1;
		}
	}

}
