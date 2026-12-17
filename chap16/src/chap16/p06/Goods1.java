package chap16.p06;

public class Goods1 {
	// 멤변
	private Apple apple;

	// 생성자(매생)
	public Goods1(Apple apple) {
		super();
		this.apple = apple;
	}

	// 멤함
	public Apple getApple() {
		return apple;
	}

	public void setApple(Apple apple) {
		this.apple = apple;
	}

}
