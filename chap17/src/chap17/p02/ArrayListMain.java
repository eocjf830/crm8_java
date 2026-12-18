package chap17.p02;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ArrayListMain {

	public static void main(String[] args) {
		// (부모 :List(자식 : AarrayList, LinkedList, Vector) C U R D S
		// String[] a1 = new String[10];
		ArrayList<String> al = new ArrayList<String>();
		// 1. 삽입 방법
		al.add("가");
		al.add("나");
		al.add("다");
		al.add("라");
		al.add("마");
		al.add("바");
		al.add("사");
		System.out.printf("list size : %d \n", al.size());
		System.out.printf("list toStriong : %s \n", al.toString());

		// 2.제거 방법
		al.remove("다");
		al.remove("마");
		System.out.printf("list size : %d \n", al.size());
		System.out.printf("list toStriong : %s \n", al.toString());
		
		// 3.추가[가, 나, 라, 바, 사] "라 <- 있는 위치에 -> 차"를 추가한다.
		al.add(2, "차");
		System.out.printf("al.add(2, 차)list toStriong : %s \n", al.toString());
		
		//4.다른 리스트를 현재 리스트 추가 방법
		//[가, 나, 차, 라, 바, 사] + [카, 타] =>[가, 나, 차, 라, 바, 사, 카, 타] 
		ArrayList<String> al2 = new ArrayList<String>();
		al2.add("카");
		al2.add("타");
		al.addAll(al2);
		System.out.printf("al.addAll(al2) list toStriong : %s \n", al.toString());
		
//		// 3.Arrays.asList(...) 바뀌는방법 /=> 추가,삭제는 안된다.
//		List<Integer> list = Arrays.asList(1, 2, 3, 4);
//		System.out.printf("Arrays.asList list size : %d \n", list.size());
//		System.out.printf("Arrays.asList list toStriong : %s \n", list.toString());
//		// list.add(5);
//		// list.remove(0);
//		list.set(0,10);
//		System.out.printf("Arrays.asList list toStriong : %s \n", list.toString());

	}

}
