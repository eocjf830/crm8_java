package chap16.p06;

public class Goods<T> {
	// 멤변
	private T t;

	// 생성자(디생)
	public Goods(T t) {
		super();
		this.t = t;
	}

	// 멤함
	public T getT() {
		return this.t;
	}

	public void setT(T t) {
		this.t = t;
	}

}
