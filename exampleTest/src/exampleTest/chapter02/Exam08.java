package exampleTest.chapter02;

import java.util.Scanner;
import java.util.regex.Pattern;

public class Exam08 {

	public static void main(String[] args) {

		Scanner scan = new Scanner(System.in);
		String pattern = "\\d{6}\\-[1-4]\\d{6}"; // 숫자만

		try {
			// 1.주민번호입력
			System.out.print("주민번호입력:");
			String registNumber = scan.nextLine();
			boolean flag = Pattern.matches(pattern, registNumber);
			if (flag == false) {
				throw new RegistPatternException("주민번호 패턴 오류발생");
			}
			// 2.남자인지 여자인지 구별
			char gender = registNumber.charAt(7);
			switch (gender) {
			case '1':
			case '3':
				System.out.println("남자");
				break;
			case '2':
			case '4':
				System.out.println("여자");
				break;
			default:
				System.out.println("잘못입력으로 성별구별이 쉽지않습니다.!");
				break;
			}
		} catch (RegistPatternException e) {
			System.out.println("주민번호 패턴예외발생");
			System.out.println(e.getMessage());
		} catch (Exception e) {
			System.out.println("예외발생");
			e.printStackTrace();
		} finally {
			scan.close();

		}

		System.out.println("The end!");
	}

}
