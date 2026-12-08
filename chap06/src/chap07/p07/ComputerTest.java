package chap07.p07;

public class ComputerTest {

	public static void main(String[] args) {
		Computer score = new Computer();
		Computer score2 = new Computer("시험", 6, 2, false, 65, 63, 81, 73);
		score.setName("김땡땡");
		score.setLecture(6);
		score.setNo(2);
		score.setGender(false);
		score.setInformation(65);
		score.setGeneral(63);
		score.setPowerPoint(81);
		score.setExcel(75);
		
		System.out.printf("총점 = %4d \n",score.total());
		System.out.printf("평균 = %.4f \n",score.average());
		System.out.printf("%s \n",score.toString());
		System.out.printf("총점 = %4d \n",score2.total());
		System.out.printf("평균 = %.4f \n",score2.average());
		System.out.printf("%s \n",score2.toString());
		
		
	}

}
