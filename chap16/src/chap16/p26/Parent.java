package chap16.p26;

public class Parent<T> {
	private T t;
	public Parent() {
		t = null;
	}
	public T getT() {
		return t;
	}
	public void setT(T t) {
		this.t = t;
	}
	
}
