package chap17.p02;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Vector;

public class VectorMain {

	public static void main(String[] args) {
		List<String> al = new Vector();
		//1.삽입 add
		al.add("가");
		al.add("나");
		al.add("다");
		al.add("라");
		al.add("마");
		al.add("바");
		al.add("사");
		System.out.printf("ArrayList<String> al = new ArrayList<String>() : %s \n",al.toString());
		
//		//2.제거 rem
		al.remove("나");
		al.remove("다");
		System.out.printf("ArrayList<String> al = new ArrayList<String>() : %s \n",al.toString());
//		
//		//3. "차,파"추가
		al.add(2, "차");
		System.out.printf("ArrayList<String> al : %s \n",al.toString());
//		
//		//4. "위치 "나"
		Vector<String> al2 = new Vector<String>();
		al2.add("카");
		al2.add("타");
		al.addAll(1, al2);
		System.out.printf("ArrayList<String> al : %s \n",al.toString());
//		
//		//5. 변경 아 변경
		al.set(1, "아");
		System.out.printf("ArrayList<String> al : %s \n",al.toString());
		
//		//6. 삭제 아 inedx로 rem
		al.remove(1);
		System.out.printf("ArrayList<String> al : %s \n",al.toString());
//		
//		//7. 삭제 카를 제거 Object
		al.remove("카");
		System.out.printf("ArrayList<String> al : %s \n",al.toString());
		
//		//8. 모두삭제방법 (clear, isEmpty, size)
		al.clear();
		System.out.printf("ArrayList<String> al : %s \n",al.toString());
		System.out.printf("ArrayList<String> al : %s \n",al.isEmpty());
		System.out.printf("ArrayList<String> al : %s \n",al.size());
		
//		//9. 반복문 가나다 추가하고 출력
		al.add("가");
		al.add("나");
		al.add("다");
		for (int i = 0; i < al.size(); i++) {
			System.out.printf("al.get[%d] : %s \n",i,al.get(i));
		}
		System.out.println();
//		
//		//10.리스트를 배열 [가,나,다] 출력 [object]
		Object[] objArray = al.toArray();
		System.out.printf("Object[] objArray = al.toArray() : %s \n",Arrays.toString(objArray));
		
//		//11. 리스트를 배열로 만들고 배열내용을 출력한다. Object[] 받지않고 해당되는 String[] 받는다
		String[] strArray1 = al.toArray(new String[0]);
		System.out.printf("String[] strArray1 = al.toArray(new String[0]) : %s \n",Arrays.toString(strArray1));
		
		//12.리스트를 배열로 만들고 배열내용을 출력한다. Object[] 받지않고 해당되는 String[4] 받는다.
		String[] strArray2 = al.toArray(new String[4]);
		System.out.printf("String[] strArray2 = al.toArray(new String[4]) : %s \n",Arrays.toString(strArray2));
		
		//13.배열을 리스트로 변경한다. String[] strArr3 = new String[]{"다", "라", "바"} => list<String>
    //조심(정적리스트): 삭제, 추가안됨, 수정됨 
		String[] strArray3 = new String[] {"다", "라", "바"};
		List<String> al4 = Arrays.asList(strArray3);
		System.out.printf("String[] strArray3 = new String[] {다, 라, 바} : %s \n",Arrays.toString(strArray3));
		
		//14.배열을 리스트로 변경한다. String[] strArr4 = new String[]{"다", "라", "바"} => list<String>
    //조심(정적리스트): 삭제, 추가, 수정 모두 가능할 수 있는 리스트 만들어줄것
		String[] strArray4 = new String[] {"다","라","바"};
		Vector<String> al5 = new Vector<String>(Arrays.asList(strArray4));
		System.out.printf("String[] strArr4 = new String[]{다, 라, 바} : %s \n",al5.toString());
		
	}
}


