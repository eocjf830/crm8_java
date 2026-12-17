package chap16.p04;

public class Goods {
	// 멤변
	private Object object;

	// 생성자(디생)
	public Goods(Object object) {
		super();
		this.object = object;
	}

	// 멤함
	public Object getObject() {
		return object;
	}

	public void setObject(Object object) {
		this.object = object;
	}

}
