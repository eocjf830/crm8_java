package chap09.p15;

public class StaticTest {

	public static void main(String[] args) {
		Student student1 = new Student("대철", 100, 100, 100);
		Student student2 = new Student("중철", 80, 80, 80);
		Student student3 = new Student("소철", 70, 70, 70);
		// 공통인 학교이름
		Student.shooLname = "낙생고";

		// 출력
		System.out.printf("%s \n", student1);
		System.out.printf("%s \n", student2);
		System.out.printf("%s \n", student3);

		// 카운트체크 출력
		System.out.printf("student 객채수 %d \n", Student.studentObjectcont);
	}

}
