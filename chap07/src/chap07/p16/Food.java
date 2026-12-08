package chap07.p16;

public class Food {
	//멤버변수
	String name;
	int chicken;
	int pizza;
	int hamburger;
	int tteokbokki;
	int porkbelly;
	//디폴트 생성자 : 디생
	public Food() {
		super();
	}
	
	//매개변수 있는생성자 : 매생
	public Food(String name, int chicken, int pizza, int hamburger, int tteokbokki, int porkbelly) {
		super();
		System.out.println("매개변수 있는 생성자");
		this.name = name;
		this.chicken = chicken;
		this.pizza = pizza;
		this.hamburger = hamburger;
		this.tteokbokki = tteokbokki;
		this.porkbelly = porkbelly;
	}


	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getChicken() {
		return chicken;
	}

	public void setChicken(int chicken) {
		this.chicken = chicken;
	}

	public int getPizza() {
		return pizza;
	}

	public void setPizza(int pizza) {
		this.pizza = pizza;
	}

	public int getHamburger() {
		return hamburger;
	}

	public void setHamburger(int hamburger) {
		this.hamburger = hamburger;
	}

	public int getTteokbokki() {
		return tteokbokki;
	}

	public void setTteokbokki(int tteokbokki) {
		this.tteokbokki = tteokbokki;
	}

	public int getPorkbelly() {
		return porkbelly;
	}

	public void setPorkbelly(int porkbelly) {
		this.porkbelly = porkbelly;
	}

	// 총점 , //평균
	public int total() {
		return chicken + pizza + hamburger + tteokbokki + porkbelly;
	}

	public double average() {
		return (chicken + pizza + hamburger + tteokbokki + porkbelly) / 5.0;
	}

	// 결과
	@Override
	public String toString() {
		String strAverge = String.format("total = %d average = %.1f",total(), average());
		return "★좋아하는음식들★" + name + "\n 치킨 : " + chicken + "\n 피자 : " + pizza + "\n 햄버거 : " + hamburger + "\n 떡볶이 : "
		    + tteokbokki + "\n 삼겹살 : " + porkbelly + "\n[" + strAverge + "]";
	}

}
