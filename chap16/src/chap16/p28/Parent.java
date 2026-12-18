package chap16.p28;

public  class Parent {
	
	public <T extends Number> void print(T t) {
		System.out.println(t.toString());
	}

	
	
}

class Chile extends Parent{
	
}