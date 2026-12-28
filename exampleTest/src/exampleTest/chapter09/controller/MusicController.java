package exampleTest.chapter09.Controller;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

import exampleTest.chapter09.Model.Music;

public class MusicController {
	private List<Music> ls;

	// 생성자
	public MusicController() {
		this.ls = new ArrayList<Music>();
	}

	// 3. 전체 곡 목록 출력
	public List<Music> getLs() {
		return ls;
	}

	// 1. 마지막 위치에서 곡 추가
	public void insertLastMusic(String title, String singer) {
		if (title == null || singer == null || title.trim().length() == 0 || singer.trim().length() == 0) {
			System.out.println("노래제목과 가수를 올바르게 입력요청");
			return;
		}
		Music music = new Music(title, singer);

		for (Music music_ : ls) {
			if (music_.equals(music)) {
				System.out.println("노래제목과 가수가 중복된 데이터가 있음");
				return;
			}
		}
		ls.add(music);
		System.out.println("입력성공");
	}

	// 2. 첫 위치에서 곡 추가
	public void insertFirstMusic(String title, String singer) {
		if (title == null || singer == null || title.trim().length() == 0 || singer.trim().length() == 0) {
			System.out.println("노래제목과 가수를 올바르게 입력요청");
			return;
		}
		Music music = new Music(title, singer);

		for (Music music_ : ls) {
			if (music_.equals(music)) {
				System.out.println("노래제목과 가수가 중복된 데이터가 있음");
				return;
			}
		}
		ls.add(0, music);
		System.out.println("입력성공");
	}

	// 4. 특정 곡 검색
	public List<Music> findTitleMusic(String title) {
		if (title == null || title.trim().length() == 0) {
			System.out.println("곡을 잘못입력했습니다.");
			return null;
		}
		List<Music> findMusicList = new ArrayList<Music>();
		boolean findFlag = false;
		for (Music music : ls) {
			if (music.getTitle().equals(title)) {
				findMusicList.add(music);
				findFlag = true;
			}
			// 찾은곡이 없으면 null리턴
			if (findFlag == false) {
				return null;
			}
		}
		return findMusicList;
	}

	// 5. 특정 곡 삭제
	public String deleteTitleMusic(String title) {
		if (title == null || title.trim().length() == 0) {
			return new String("삭제할노래제목 내용을 다시 입력해주세요");
		}
		for (Music music : ls) {
			if (music.getTitle().equals(title)) {
				ls.remove(music);
				return String.format("%s 노래를 삭제성공했습니다.", title);
			}
		}
		return "삭제할 노래제목이 보이지 않습니다.";
	}

	// 6. 특정 곡 수정
	public String modifyTitleMusic(String title, String modifyTitle) {
		if (title == null || title.trim().length() == 0 || modifyTitle == null || modifyTitle.trim().length() == 0) {
			return new String("찾을노래제목과 수정할노래제목 내용을 다시 입력해주세요.");
		}
		for (Music music : ls) {
			if (music.getTitle().equals(title)) {
				music.setTitle(modifyTitle);
				return String.format("%s 노래를 %s(으)로 수정성공했습니다.", title, modifyTitle);
			}
		}
		return "수정할 노래제목이 보이지 않습니다.";
	}

	// 7. 곡명 오름차순 정렬
	public List<Music> ascendingTitleMusic() {
		Collections.sort(ls);
		
		int rank = 0;
		for (Music music : ls) {
			music.setRank(rank);
		}
		return ls;
	}

	// 8. 가수명 내림차순 정렬
	public List<Music> desendingSingerMusic() {
		Collections.sort(ls, new Comparator<Music>() {
			@Override
			public int compare(Music m1, Music m2) {
				int result = m2.getSinger().compareTo(m1.getSinger());
				if (result != 0) {
					return result;
				}
				return m2.getSinger().compareTo(m1.getTitle());
			}
		});
		return ls;
	}
}