package exampleTest.chapter07_1;

public class Run {
	public static final int CUT_LINE = 60;

	public static void main(String[] args) { 
		Student[] sArr = new Student[5];

    // 기본 생성자 : 5개의 사용 데이터로 객체 배열 초기화
    sArr[0] = new Student("김길동", "자바", 100);
    sArr[1] = new Student("박길동", "디비", 50);
    sArr[2] = new Student("이길동", "화면", 85);
    sArr[3] = new Student("정길동", "서버", 60);
    sArr[4] = new Student("홍길동", "자바", 20);

    for (Student student : sArr) {
			System.out.printf("%s\n",student.inform());
		}
    //합계와 평균
    int total = 0;
    for (Student student : sArr) {
			total = total + student.getScore();
		}
    System.out.printf("합계 = %d \n",total);
    System.out.printf("평균 = %.2f \n",(double)total/sArr.length);
    
    // 합격유무
    for (Student student : sArr) {
			if (student.getScore() >= CUT_LINE) {
				System.out.printf("%s님은 합격하셨습니다.\n",student.getName());
				
			} else {
				System.out.printf("%s님은 불합격하셨습니다.\n",student.getName());

			}
		}
	}

}
