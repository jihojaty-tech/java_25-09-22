package day16;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class StreamEx01 {

	public static void main(String[] args) {
		// Class 생성 student 멤버변수 : 이름,점수
		// student class List 생성후 객체를 추가
		List<Student> list = new ArrayList<>();
		
		System.out.println("----------학생 출력-------------");
		// 학생 출력 ex) 홍길동 : 56 10개정도 생성
		list.add(new Student("홍길동", 69));
		list.add(new Student("김길동", 89));
		list.add(new Student("이길동", 100));
		list.add(new Student("박길동", 90));
		list.add(new Student("최길동", 43));
		list.add(new Student("남길동", 64));
		list.add(new Student("백길동", 34));
		list.add(new Student("장길동", 95));
		list.add(new Student("양길동", 77));
		list.add(new Student("강길동", 23));
		
		list.stream().forEach(n -> System.out.println(n));
	
		System.out.println("------------------");
		// 점수합계 출력
		int sum = (int)list.stream()
				.mapToInt(n -> n.getScore())
				.sum();
		System.out.println("전체 학생 점수 합계 : " + sum + "점");
		
		System.out.println("------------------");
		// 전체 인원수 출력
		int totalStudent = (int)list.stream()
				.mapToInt(n -> n.getScore())
				.count();
		System.out.println("전체 학생 수 : " + totalStudent + "명");
		
		System.out.println("------------------");
		// 점수가 80점 이상인 학생의 인원수
		int num = (int)list.stream()
				.mapToInt(n -> n.getScore())
				.filter(n -> n >= 80)
				.count();
		System.out.println("80점 이상인 학생 수 : " + num + "명");
		
		System.out.println("------------------");
		// 정렬 : 이름순으로 가나다라 정렬 (이름순으로 내림차순)
		list.stream()
		.map(n -> n.getName())
		.sorted()
		.forEach(n -> System.out.println(n));
				
		System.out.println("---------이름순 오름차순---------");
		list.stream()
		.sorted(new Comparator<Student>() {

			@Override
			public int compare(Student o1, Student o2) {
				// TODO Auto-generated method stub
				return o2.getName().compareTo(o1.getName());
			}
					
		})
		.forEach(n -> System.out.println(n));
		
		System.out.println("------------------");
		// 정렬 : 점수가 높은 순으로 정렬(점수기준 내림차순)
		list.stream()
		.sorted(new Comparator<Student>() {

			@Override
			public int compare(Student o1, Student o2) {
				// TODO Auto-generated method stub
				return o2.getScore() - o1.getScore();
			}
					
		})
		.forEach(n -> System.out.println(n));
		
		
		
		// 클래스 구현용 : Comparable
		// 익명클래스용 : Comparator
		System.out.println("---Comparable 구현---");
				
		list.stream()
		.sorted()
		.forEach(System.out :: println);
				
		
		

	}

}