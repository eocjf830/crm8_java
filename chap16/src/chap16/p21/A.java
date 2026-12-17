package chap16.p21;

interface MyInterface{
	
	
	public abstract void print();
}




public class A {
	//멤버함수(Generic 메서드 : type 제한)
	public<T extends Number> void metood1(T t) {
		System.out.printf("%s \n",t.toString());
	}
	
	
	public <T extends MyInterface> void method2(T t) {
		t.print();
	}
}




