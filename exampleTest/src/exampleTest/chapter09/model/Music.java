package exampleTest.chapter09.Model;

import java.util.Objects;

public class Music implements Comparable<Music> {
	private String title;
	private String singer;
	private int rank;

	public Music() {
	}

	public Music(String title, String singer) {
		this.title = title;
		this.singer = singer;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getSinger() {
		return singer;
	}

	public void setSinger(String singer) {
		this.singer = singer;
	}
		

	public int getRank() {
		return rank;
	}

	public void setRank(int rank) {
		this.rank = rank;
	}
		

	@Override
	public String toString() {
		return "Music [title=" + title + ", singer=" + singer + ", rank=" + rank + "]";
	}

	@Override
	public int hashCode() {
		return Objects.hash(singer, title);
	}
		
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null || getClass() != obj.getClass())
			return false;
		Music other = (Music) obj;
		return Objects.equals(singer, other.singer) && Objects.equals(title, other.title);
	}
	
	@Override
	public int compareTo(Music o) {
		return o.singer.compareTo(this.singer);
	}
}