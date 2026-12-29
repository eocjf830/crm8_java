package exampleTest.chapter09.view;

import java.util.List;
import java.util.Scanner;

import exampleTest.chapter09.Controller.MusicController;
import exampleTest.chapter09.Model.Music;

public class MusicView {
	private Scanner scan = new Scanner(System.in);
	private MusicController mc = new MusicController();

	public void mainMenu() {
		boolean exitFlag = false;

		while (!exitFlag) {
			System.out.println("\n******* 메인 메뉴 *******");
			System.out.println("1. 마지막 위치에 곡 추가");
			System.out.println("2. 첫 위치에 곡 추가");
			System.out.println("3. 전체 곡 목록 출력");
			System.out.println("4. 특정 곡 검색");
			System.out.println("5. 특정 곡 삭제");
			System.out.println("6. 특정 곡 정보 수정");
			System.out.println("7. 곡명 오름차순 정렬");
			System.out.println("8. 가수명 내림차순 정렬");
			System.out.println("9. 종료");
			System.out.print("메뉴 번호 선택 : >> ");

			int menu = 0;
			try {
				menu = Integer.parseInt(scan.nextLine());
			} catch (NumberFormatException e) {
				System.out.println("올바른번호를 선택해주세요.");
				continue;
			}
			switch (menu) {
			case 1:
				System.out.printf("1.마지막위치에곡추가=== \n");
				insertLastMusic();
				break;
			case 2:
				System.out.printf("2.첫위치에곡추가=== \n");
				insertFirstMusic();
				break;
			case 3:
				System.out.printf("3.전체곡목록출력=== \n");
				printAllMusic();
				break;
			case 4:
				System.out.printf("4.특정곡검색=== \n");
				findTitleMusic();
				break;
			case 5:
				System.out.printf("5.특정곡삭제=== \n");
				deleteTitleMusic();
				break;
			case 6:
				System.out.printf("6.특정곡수정=== \n");
				modifyTitleMusic();
				break;
			case 7:
				System.out.printf("7.곡명오름차순정렬=== \n");
				ascendingTitleMusic();
				break;
			case 8:
				System.out.printf("8.가수명내림차순정렬=== \n");
				desendingSingerMusic();
				break;
			case 9:
				exitFlag = true;
				if (scan != null) {
					scan.close();
				}
				System.out.println("종료");
				break;
			default:
				System.out.printf("올바른번호를 선택해주세요. \n");
				break;
			}
		}

	}

	// 1. 마지막 위치에서 곡 추가
	private void insertLastMusic() {
		System.out.print("title:");
		String title = scan.nextLine();
		System.out.print("singer:");
		String singer = scan.nextLine();
		mc.insertLastMusic(title, singer);
	}

	// 2. 첫 위치에서 곡 추가
	private void insertFirstMusic() {
		System.out.print("title:");
		String title = scan.nextLine();
		System.out.print("singer:");
		String singer = scan.nextLine();
		mc.insertFirstMusic(title, singer);
	}

	// 3. 전체 곡 목록 출력
	private void printAllMusic() {
		List<Music> ls = mc.getLs();
		if (ls.isEmpty()) {
			System.out.println("등록된 곡이 없습니다.");
			return;
		}
		for (Music music : ls) {
			System.out.println(music.toString());
		}
	}

	// 4. 특정 곡 검색
	private void findTitleMusic() {
		System.out.print("찾을노래제목>>");
		String title = scan.nextLine();
		List<Music> findList = mc.findTitleMusic(title);

		if (findList == null) {
			return;
		}
		if (findList.isEmpty()) {
			System.out.println("검색한 곡이 없습니다.");
		} else {
			for (Music music : findList) {
				System.out.println(music.toString());
			}
		}
	}

	// 5. 특정 곡 삭제
	private void deleteTitleMusic() {
		System.out.print("삭제할노래제목>>");
		String title = scan.nextLine();
		String returnMessage = mc.deleteTitleMusic(title);
		System.out.println(returnMessage);
	}

	// 6. 특정 곡 정보 수정
	private void modifyTitleMusic() {
		System.out.print("찾을노래제목>>");
		String title = scan.nextLine();
		System.out.print("수정할노래제목>>");
		String modifyTitle = scan.nextLine();
		String message = mc.modifyTitleMusic(title, modifyTitle);
		System.out.println(message);
	}

	// 7. 곡명 오름차순 정렬
	private void ascendingTitleMusic() {
		List<Music> list = mc.ascendingTitleMusic();
		if (list.isEmpty()) {
			System.out.println("정렬할 곡이 없습니다.");
			return;
		}
		for (Music music : list) {
			System.out.println(music.toString());
		}
	}

	// 8. 가수명 내림차순 정렬
	private void desendingSingerMusic() {
		List<Music> list = mc.desendingSingerMusic();
		if (list.isEmpty()) {
			System.out.println("정렬할 곡이 없습니다.");
			return;
		}
		for (Music music : list) {
			System.out.println(music.toString());
		}
	}
}