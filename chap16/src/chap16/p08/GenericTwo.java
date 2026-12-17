package chap16.p08;

public class GenericTwo {
	//멤변
	private Object obj1;
	private Object obj2;
	//생성자(매생)
	public GenericTwo() {
		this.obj1 = null;
		this.obj2 = null;
	}
	//멤함(겟터,셋터)
	public Object getObj1() {
		return obj1;
	}
	public void setObj1(Object obj) {
		this.obj1 = obj;
	}
	public Object getObj2() {
		return obj2;
	}
	public void setObj2(Object obj2) {
		this.obj2 = obj2;
	}
	
	
	

}
