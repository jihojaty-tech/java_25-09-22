package day16;

import java.util.ArrayList;
import java.util.stream.Stream;

public class Stream02 {

	public static void main(String[] args) {
		// 
				/* - 최종연산 : 마지막에 하나만 사용해야함
				 * forEach() : 리스트내를 순회하며 요소의 값을 얻어 구성(for문이라고 생각하면 됨)
				 * findFirst() : 조건에 일치하는 요소중 가장 앞에 있는 요소 리턴
				 * findAny() :  조건에 일치하는 요소중 가장 먼저 탐색되는 요소 리턴
				 * anyMatch() : 조건에 맞는 요소가 하나라도 맞으면 true를 리턴
				 * allMatch() : 조건에 맞는 요소가 모두 맞으면 true를 리턴
				 * noneMatch() : 조건에 맞는 요소가 없다면 true를 리턴
				 * count(), min(), max() : 개수, 작은값, 큰값을 리턴
				 * sum(), average() : 요소의 합계, 요소의 평균을 리턴
				 * collect() : 스트림내의 요소를 수집하여 사용자가 원하는 형태로 반환 
				 * toArray() : 배열로 리턴 , toList() : 리스트로 리턴
				 * */
				ArrayList<Integer> list = new ArrayList<>();
				
				for(int i = 0; i < 10; i++) {
					list.add((int)(Math.random()*10)+1);
				}
				System.out.println(list);
				// list를 스트림으로 구성
				list.stream().forEach(n -> System.out.println(n));
				
				System.out.println("---------중복제거 출력-----------");
				// 중복제거 => 출력
				list.stream().distinct().forEach(a -> System.out.println(a));

				System.out.println("----중복제거 및 정렬 후 출력----");
				// 중복제거,정렬 => 출력
				list.stream()
				.distinct()
				.sorted()
				.forEach(a -> System.out.println(a));
				
				System.out.println("---중복제거 후 합계 출력---");
				// 중복제거 후 합계
				int sum = list.stream()
				.distinct()
				.mapToInt(n -> n.intValue()) //  Stream<Integer> => IntStream 이렇게 바꿈
				.sum();
				System.out.println(sum);
				
				// 스트림 객체 생성
				Stream<Integer> stream01 = Stream.of(10,20,30,40,50);
				int total = stream01
				.mapToInt(n -> n.intValue())
				.sum();
				System.out.println(total);
				
				// 스트림 객체는 1회성 이미 소모되어서 사용불가 // 오류문구는 안 뜨지만 익셉션 발생해서 실행안됨
//				OptionalDouble od = stream01
//				.mapToInt(n -> n.intValue())
//				.average();
//				System.out.println(od);
//				

	}

}
