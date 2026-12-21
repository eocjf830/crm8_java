package chap17.p47;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

public class SetMain {

	public static void main(String[] args) {
		HashSet<String> al = new HashSet<String>();
		// 1.삽입 add
		al.add("가");
		al.add("나");
		al.add("다");
		al.add("라");
		al.add("마");
		al.add("바");
		al.add("사");
		al.add("가");
		System.out.printf("set.toString : %s \n", al.toString());

		// 2.제거 rem
		al.remove("다");
		al.remove("마");
		System.out.printf("al.remove(다) al.remove(마) : %s \n", al.toString());

		// 3. "차,파"위치에 추가 -> set 인덱스없기때문에 안됨.
		al.add("차");
		System.out.printf("al.add(차) : %s \n", al.toString());

		// 4. "위치 "나"
		HashSet<String> al2 = new HashSet<String>();
		al2.add("카");
		al2.add("타");
		al.addAll(al2);
		System.out.printf("al.addAll(al2) + [카,타] : %s \n", al.toString());

		// 5. 변경 아 변경
		HashSet<String> al3 = new HashSet<String>();
		al3.add("파");
		al3.add("하");
		al.addAll(al3);
		System.out.printf("al.addAll(al3) +[파,하] : %s \n", al.toString());

		// 6. 삭제 아 inedx로 rem -> al.set(1,"아) 이내용은 인덱스가 없으므로 안됨.
		// (remove와 add 사용함)
		al.remove("파");
		al.add("아");
		System.out.printf("al.remove(파) al.add(아) : %s \n", al.toString());

		// 7. 삭제 카를 제거 (Object 통해서 삭제)
		// al.remove(1)
		al.remove("아");
		System.out.printf("al.remove(아) : %s \n", al.toString());

		// 8. 모두삭제방법 (clear, isEmpty, size)
		al.clear();
		System.out.printf("al.clear() : %s \n", al.toString());
		System.out.printf("al.isEmpty() : %s \n", al.isEmpty());
		System.out.printf("al.size() : %s \n", al.size());

		// 9. 가,나,다 추가하고 반복문을 출력한다.
		// set 인덱스가 없기 때문에 반복문을 통해서 가져올 방법이 없다.
		al.add("가");
		al.add("나");
		al.add("다");
		for (String str : al) {
			System.out.printf("%-4s", str);

		}
		System.out.println();
		
		//9-2. 가,나,다 추가하고 반복문을 출력한다.
		// set 인덱스가 없기 때문에 반복문을 통해서 가져올 방법이 없다.
		// 향상된 for문을 활용해서 가져온다. => for each문
		// 향상된 for문이 등장하기 전에 사용했던 방법
		// iterator(), hasNext(), next()
		HashSet<String> set = new HashSet<String>();
			set.add("가");
			set.add("나");
			set.add("다");
			//1) HashSet -> Iterator<T> 변경한다.
			Iterator<String> iterator = set.iterator();
			//2) 반목문
			while (iterator.hasNext() == true) {
				String str = (String) iterator.next();
				System.out.printf("%-4s", str);
			}			
			System.out.println();

		// 10.리스트를 배열 [가,나,다] 출력 [object]
		Object[] objArray = al.toArray();
		System.out.printf("Object[] objArray = al.toArray() :\n %s \n", Arrays.toString(objArray));

		// 11. 리스트를 배열로 만들고 배열내용을 출력한다. Object[] 받지않고 해당되는 String[] 받는다
		String[] strArray1 = al.toArray(new String[0]);
		System.out.printf("String[] strArray1 = al.toArray(new String[0]) :\n %s \n", Arrays.toString(strArray1));

		// 12.리스트를 배열로 만들고 배열내용을 출력한다. Object[] 받지않고 해당되는 String[4] 받는다.
		String[] strArray2 = al.toArray(new String[4]);
		System.out.printf("String[] strArray2 = al.toArray(new String[4]) :\n %s \n", Arrays.toString(strArray2));

		// 13.배열을 리스트로 변경한다. String[] strArr4 = new String[]{"다", "라", "바"} =>
		// list<String>
		// 조심(정적리스트): 삭제, 추가, 수정 모두 가능할 수 있는 리스트 만들어줄것
		String[] strArray4 = new String[] { "다", "라", "바" };
		HashSet<String> al5 = new HashSet<String>(Arrays.asList(strArray4));
		System.out.printf("HashSet<String>(Arrays.asList(strArray4)) :\n %s \n", al5.toString());
		al5.add("사");
		al5.remove("다");
		System.out.printf("al5.add(사) al5.remove(다) : \n %s \n", al5.toString());
		
		//14 set 내용중에 원하는 객체가 있는지 체크하는 함수
		// contians(Object obj)
		// al5 [바,라,사]
		System.out.printf("al5[바, 라, 사] = al5.contains(바) : %s \n", al5.contains("바"));
		System.out.printf("al5[바, 라, 사] = al5.contains(바) : %s \n", al5.contains("가"));
		
		//15. new String("가"), new String("나"), new String("다") 추가
		Set<String> set2 = new HashSet<String>();
		set2.add(new String("가"));
		set2.add(new String("나"));
		set2.add(new String("다"));
		System.out.printf("set2 toString : %s \n", set.toString());
		
		Set<Student> set3 = new HashSet<Student>();
		set3.add(new Student(1,"홍길동"));
		set3.add(new Student(2,"구길동"));
		set3.add(new Student(3,"저길동"));
		set3.add(new Student(1,"홍길동"));
		System.out.printf("set3 toString : %s \n", set3.toString());
		
		

	}
}
