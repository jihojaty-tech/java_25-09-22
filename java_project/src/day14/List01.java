package day14;

import java.util.ArrayList;
import java.util.List;

public class List01 {

	public static void main(String[] args) {
		// List => ArrayList
		List<Integer> list = new ArrayList<>();
		
		// add() : 요소를 추가
		list.add(1); // 오토박싱 int => Integer 로 박싱되서 저장
		list.add(new Integer(2)); // 직접 Integer 객체를 생성 후 저장 (잘 사용하지 않음)
		list.add(3);
		
		System.out.println(list); // 자체 toString() 장착 자동 호출
		
		// get(index) : index 번지의 값을 가져오기
		// arr[0] 와 같은 의미
		System.out.println(list.get(0));
		System.out.println(list.get(1));
		System.out.println(list.get(2));
		
		// set(index, 값) : index 번지의 값을 저장하기 , 값이 있다면 덮어씀
		// arr[0] = 10; 이렇게 넣었던 것과 같은의미
		list.set(0, 10);
		System.out.println(list);
		
		System.out.println("---for문으로 리스트 출력---");
		// list는 length가 없고 size가 있음 list.size()
		// size() : list의 총 갯수
		int sum = 0;
		for(int i = 0; i < list.size(); i++) {
			System.out.println(list.get(i));
			sum += list.get(i); // 오토언박싱 Integer => int
		}
		System.out.println(sum);
		
		// remove(index) : index 번지의 값을 삭제
		// remove(object) : object 값을 삭제
		System.out.println(list.remove(0)); // int로 리턴을 함
//		list.remove(0);
		Integer r = 3;
		list.remove(r); // 3을 가지고 있는 index번지를 삭제함
		System.out.println(list.remove(r)); // boolean형으로 리턴 얘가 r 값을 가지고 있으면 true 리턴하고 삭제함
		System.out.println(list);
		
		System.out.println("---------------추가--------------------");
		// list 1~10까지 추가하고 출력 (for문 사용)
		ArrayList<Integer> list1 = new ArrayList<Integer>();
		for(int i = 1; i <= 10; i++) {
			list1.add(i);
		}
		System.out.println(list1);
		
		// index 4에 있는 값을 11로 변경
		list1.set(4, 11);
		System.out.println(list1);
		
		// contains(object) : list object가 있는지 체크
		System.out.println(list1.contains(1));
		
		// clear() : 리스트 비우기 (전부 삭제)
		list1.clear();
		System.out.println(list1);
		
		// isEmpty() : 리스트가 비어있는지 체크
		System.out.println(list1.isEmpty());
		System.out.println(list.isEmpty());
		
		
	}

}
