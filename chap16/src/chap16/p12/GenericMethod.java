package chap16.p12;

public class GenericMethod {
	//멤변
	//생성자
	//멤함
	public <T> T method1(T t) {
		
		return t;
	}
	public <T> boolean method2(T t1, T t2) {
		return t1.equals(t2);
	}
	public <T,S> void method3(T t, S s) {
		System.out.printf("obj1 = %s \n", t.toString());
		System.out.printf("obj2 = %s \n", s.toString());
		
	}
}
