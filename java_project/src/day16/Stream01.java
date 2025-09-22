package day16;

import java.util.Arrays;
import java.util.List;
import java.util.OptionalDouble;
import java.util.OptionalInt;
import java.util.stream.Collectors;

public class Stream01 {

	public static void main(String[] args) {
		// Stream(스트림)
		/* - 자료구조를 복사하여 스트림 객체로 생성
		 * - 스트림을 이용한 연산을 수행
		 * - 연산을 수행한 스트림은 소모됨(없어짐).
		 * - 스트림은 기존 자료를 변경할 수 없음
		 * - 메서드 체이닝 방식을 사용
		 * - 스트림만의 연산을 가지고 있음
		 * 
		 * 중간연산 / 최종연산(최종연산을 하고 나면 스트림이 소모되서 없어짐)
		 * 
		 * - 중간연산 : 중간에 이어서 사용 (중복사용가능)
		 * fileter() : 조건에 맞는 결과값을 필터링 (if문이라고 생각하면 됨)
		 * distinct() : 중복된 값 제거
		 * map() : 요소의 값을 원하는 값으로 변환, 형변환 할 때 많이 사용(형변환이라고 생각하면 됨)
		 * sorted() : 정렬
		 * ----여기까지가 주로 사용하는 중간연산----
		 * peek() : 작업 수행 후 스트림 리턴
		 * skip() : 스트림의 일부를 건너뜀
		 * limit() : 스트림의 일부를 잘라냄
		 * 
		 * 
		 * - 최종연산 : 마지막에 하나만 사용해야함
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
		
		int arr[] = {1,2,3,4,3,6,5,4,2,8,9,2};
		
		int sum = 0;
		for(int i = 0; i < arr.length; i++) {
			sum+=arr[i];
		}
		System.out.println(sum);
		
		System.out.println("--stream을 이용한 합계 구하기--");
		// 배열을 스트림으로 구성
		int s = Arrays.stream(arr).sum(); // 반드시 스트림으로 구성하고 스트림연산을 사용해야함
		System.out.println(s);
		
//		IntStream is = Arrays.stream(arr);
//		System.out.println(is.sum());
//		System.out.println(is.count()); // 이미 sum()을 사용하였을 때 소모가 되어서 count로 사용하면 소모되어서 사용불가
		
		// count()
		long l = Arrays.stream(arr).count(); 
		System.out.println(l);
		
		// average()
		// Optional : null 방지 Optional로 한 번 감쌈
		OptionalDouble ob = Arrays.stream(arr).average();
		System.out.println(ob.getAsDouble());
		
		// filter
		// filter에 람다식함수를 이용
		int s2 = Arrays.stream(arr).filter(n -> n >= 5).sum();
		System.out.println(s2);
		
		// intStream을 조건에 맞는 값만 추출하여 List로 리턴
		List<Integer> list2 = Arrays.stream(arr)
				.filter(n->n>=5)
				.boxed() // IntStream => Stream<Integer> 이렇게 바꾸는 연산(?)
				.collect(Collectors.toList());
		System.out.println(list2);
				
				
		// IntStream을 조건에 맞는 값만 추출하여 배열로 리턴
		int arr2[] = Arrays.stream(arr)
					.filter(n->n>=5)
					.toArray();
		System.out.println(Arrays.toString(arr2));
		
		
		boolean any = Arrays.stream(arr).anyMatch(n -> n == 5);
		System.out.println(any);
		
		// findFirst()
		// 5보다 큰 수 중에 가장 먼저 오는 값을 찾는 걸 리턴
		OptionalInt oi = Arrays.stream(arr)
				.filter(n -> n >= 5)
				.findFirst();
		System.out.println(oi);
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	}

}
