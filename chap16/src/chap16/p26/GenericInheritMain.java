package chap16.p26;

public class GenericInheritMain {

	public static void main(String[] args) {
		Parent<String> parent = new Parent<>();
		parent.setT("홍길동");
		String str = parent.getT();
		System.out.printf("str = %s \n",str);

	}

}
