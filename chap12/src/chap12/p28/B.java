package chap12.p28;

public interface B {
	// 멤변(정적멤버함수,정상수 : 명시적초기값)
	int B_DATA = 20;

	// 생성자없음(힙영역 객체를 만들수 없다)
	// 멤함(추상멤버함수)
	void bcd();
}
