package chap16.p08;

public class GenericTwo2<T,S> {
	//멤변
	private T t;
	private S s;
	//생성자(매생)
	public GenericTwo2() {
		this.t = null;
		this.s = null;
	}
	//멤함(겟터,셋터)
	public T getT() {
		return t;
	}
	public void setT(T t) {
		this.t = t;
	}
	public S getS() {
		return s;
	}
	public void setS(S s) {
		this.s = s;
	}
	
	
	

}
