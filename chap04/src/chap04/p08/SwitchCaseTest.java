package chap04.p08;

public class SwitchCaseTest {

	public static void main(String[] args) {
		// switch case문을 if(){}else if(){}else if(){}else{} 변환
		String score = "1";
		switch (score) {
		case "1":
			System.out.printf("%s => A학점 \n", score);
			break;
		case "2":
			System.out.printf("%s => B학점 \n", score);
			break;
		case "3":
			System.out.printf("%s => C학점 \n", score);
			break;
		case "4":
			System.out.printf("%s => D학점 \n", score);
			break;
		default:
			System.out.printf("%s => F학점 \n",score);
			break;
		}
		
		if (score.equals("1")) {
			
		} else if(){

		} else if(){

		} else if(){

		} else 
		
		System.out.printf("The end");
	}

}
