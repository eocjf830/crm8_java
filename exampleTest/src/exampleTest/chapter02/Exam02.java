package exampleTest.chapter02;

public class Exam02 {

	public static void main(String[] args) {
		// 키보드로두개의정수를입력받아두수의합, 차, 곱, 나누기한몫과나머지를출력하세요.
		
		  Scanner scanner = new Scanner(System.in);

      System.out.print("첫 번째 정수 : ");
      int num1 = scanner.nextInt();

      System.out.print("두 번째 정수 : ");
      int num2 = scanner.nextInt();

      System.out.println("더하기 결과 : " + (num1 + num2));
      System.out.println("빼기 결과 : " + (num1 - num2));
      System.out.println("곱하기 결과 : " + (num1 * num2));
      System.out.println("나누기 몫 결과 : " + (num1 / num2));
      System.out.println("나누기 나머지 결과 : " + (num1 % num2));

      scanner.close();
  }

  
  public static void main(String[] args) {
      new Scanner().practice2();
  }

	}


