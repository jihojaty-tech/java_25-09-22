package day16;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class StreamEx02 {

	public static void main(String[] args) {
		/* 여행사 상품
		 * 여행비용이 15세 이상은 100만원 , 15세 미만은 80만원으로 계산
		 * 고객 5명이 패키지 여행을 떠난다고 가정했을 경우
		 * 1. 비용을 계산 => 출력
		 * 2. 고객명단 출력
		 * 
		 * Customer 클래스 생성 ArrayList로 관리
		 * Ex) 
		 * 이름 : 홍길동 나이 : 40 비용 : 100만원
		 * 이름 : 봉미선 나이 : 40 비용 : 100만원
		 * 이름 : 짱구  나이 : 5 비용 : 80만원
		 * 이름 : 짱아  나이 : 2 비용 : 80만원
		 * 이름 : 신형식  나이 : 40 비용 : 10만원
		 * 총 여행 경비 : 370만원
		 * 
		 * 3. 20세 이상 성인 고객 명단 출력 (이름순으로 정렬)
		 * */
		ArrayList<Customer> list = new ArrayList<Customer>();
	
		
		list.add(new Customer("신형만", 35));
		list.add(new Customer("봉미선", 29));
		list.add(new Customer("짱구", 5));
		list.add(new Customer("짱아", 2));
		list.add(new Customer("흰둥이", 3));
		
		System.out.println("---- 총 가격 ----");
		int sum = list.stream().mapToInt(n -> n.getPrice())
		.sum();
		System.out.println("총 가격 : " + sum + "만원 입니다.");
		
		System.out.println("---- 전체 명단 출력 ----");
		list.stream().forEach(n -> System.out.println(n));
		
		System.out.println("----20세 이상 성인 고객 명단 출력 (이름순으로 정렬)----");
		 list.stream().filter(n -> n.getAge() >= 20)
				.sorted(new Comparator<Customer>() {
					public int compare(Customer o1 , Customer o2) {
						return o1.getName().compareTo(o2.getName());
					}
				})
				.forEach(n -> System.out.println(n));
		
		
	
		
		
		
		
		
		
		
		
		
	}

}
