package exampleTest.chapter09.view;

import java.util.Scanner;

import exampleTest.chapter09.controller.MusicController;

public class MusicView {
	private MusicController mc;
	private Scanner scan;
	
	public MusicView() {
		mc = new MusicController();
		scan = new Scanner(System.in);
	}
	
	public void musicMeun() {
		boolean exitflag = false;
		while (!exitflag) {
			System.out.println("1.마지막위치에서 곡추가 \n 2.첫 위치에 곡 추가 \n3.전체 곡 목록 출력 \n4.특정 곡 검색n\"
					+ "5.특정 곡 삭제 6. 특정 곡 정보 수정 7. 곡명 오름차순 정렬 8. 가수명 내림차순 정렬 9.종료 \n >>");
			int no = Integer.parseInt(scan.nextLine());
			switch (no) {
			case 1:
				System.out.println("1.마지막위치에서 곡추가 \\n");
				break;
			case 2:
				System.out.println("2.첫 위치에 곡 추가 \\n");
				
				break;
			case 3:
				System.out.println("3.전체 곡 목록 출력 \\n");

				break;
			case 4:
				System.out.println("4.특정 곡 검색 \\n");

				break;
			case 5:
				System.out.println("5.특정 곡 삭제 \\n");

				break;
			case 6:
				System.out.println("6. 특정 곡 정보 수정 \\n");

				break;
			case 7:
				System.out.println("7. 곡명 오름차순 정렬 \\n");

				break;
			case 8:
				System.out.println("8. 가수명 내림차순 정렬 \\n");

				break;
			case 9:
				System.out.println("9.종료 \\n");

				exitflag = ture;
				if (scan != null) {
					
				}
				break;

			default:
				break;
			}
		}
	}

}
