package exampleTest.chapter10.Model;

import java.util.Comparator;

public class DescTotal implements Comparator<Object> {

//총점 내림차순
	@Override
	public int compare(Object o1, Object o2) {
		Student s1 = (Student) o1;
		Student s2 = (Student) o2;
		return Integer.compare(s2.getTotal(), s1.getTotal());
	}
}