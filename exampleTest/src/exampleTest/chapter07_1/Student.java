package exampleTest.chapter07_1;

import java.util.Objects;

public class Student implements Comparable<Student>{
	 private String name;    
   private String subject; 
   private int score;      

   // 기본 생성자 
   public Student() {
  	 this(null, null, 0);
   }

  
   public Student(String name, String subject, int score) {
       this.name = name;
       this.subject = subject;
       this.score = score;
   }

   // 겟터 / 셋터
   public String getName() {
       return name;
   }

   public void setName(String name) {
       this.name = name;
   }

   public String getSubject() {
       return subject;
   }

   public void setSubject(String subject) {
       this.subject = subject;
   }

   public int getScore() {
       return score;
   }

   public void setScore(int score) {
       this.score = score;
   }

   // 학생 정보 문자열 반환
   public String inform() {
  	return String.format("이름 : %s 과목 : %s 점수 :%d ",name,subject,score);
  	 
   }
   
   @Override
  public int hashCode() {
  	return Objects.hash(name);
  }
   
   @Override
  public boolean equals(Object obj) {
  	 if (!(obj instanceof Student)) {
			return false;
		}
  	 Student s = (Student)obj;
  	return this.name.equals(s.name);
  }


	 @Override
	 public int compareTo(Student o) {
		return this.name.compareTo(o.name);
	 }
	
		
	// 이너클래스(인스턴스 이너클래스, 정적 이너클래스, 지역 이너클래스)
	// 이너인터페이스(정적 이너인터페이스)
}
