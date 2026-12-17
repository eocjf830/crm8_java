package chap16.p06;

public class Goods2 {
	// 멤변
	private Pencil pencil;

	// 생성자(디생)
	public Goods2(Pencil pencil) {
		super();
		this.pencil = pencil;
	}

	// 멤함
	public Pencil getApple() {
		return pencil;
	}

	public void setPencil(Pencil pencil) {
		this.pencil = pencil;
	}

}
