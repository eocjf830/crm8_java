package chap13.p04;

import chap13.p04.A.InnerA;

public class InnerMain {

	public static void main(String[] args) {
		// A 클래스 안에 있는 InnerA 클래스 (인스턴스멤버클래스)를 사용해보자.
		//1번 outer class를 객체먼저 만든다. A a = new A();
		//2번 a 객체를 이용해서 inner class를 객체를 만든다.
		// A.InnerA innera = a.new InnerA();
		A a = new A(10);
		//InnerA innerA = new InnerA();
		A.InnerA innera =	a.new InnerA();
		innera.bcd();
		System.out.printf("a.toString() = %s \n",a.toString());
			
	}

}
