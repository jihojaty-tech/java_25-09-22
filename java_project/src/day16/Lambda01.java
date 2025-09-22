package day16;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

public class Lambda01 {

	public static void main(String[] args) {
		// Lambda : 람다식 (식을 단순하게 표현하는 방법)
		// () -> {}
		// 메서드를 간결한 함수식으로 표현한 것
		/* lambda : 외부 자료의 부수적인 영향을 주지 않도록 구현하는 방식
		 * stream : 자료의 대상과 상관없이 동일한 연산을 수행할 수 있도록
		 * 			해주는 반복자
		 * - 메서드 체이닝 기법 사용
		 * 
		 * - 람다의 장점 : 코드 간결성 , 병렬처리 가능, 불필요한 연산 최소화
		 * - 람다의 단점 : 코드 가독성이 떨어짐, 반복문 사용시 성능 저하
		 * 
		 * - 람다 표현식
		 * (매개변수) -> {구현;}
		 * - 매개변수가 1개면 괄호() 생략가능
		 * ex) a -> {return a+1}; // 이렇게 괄호 생략가능
		 * ex) (a,b) -> {return a+b}; // 이럴땐 괄호가 들어가야됨
		 * 
		 * - return이 없는 경우 중괄호{} 생략가능
		 * 
		 * ex) (a,b) -> a+b; // 이렇게 중괄호 생략가능
		 * - a -> return a; // 이럴 경우 오류남
		 * */
		
		String a = "abcdefg@naver.com";
		int index = a.substring(0,5).concat("bcd").indexOf("@");

		List<Integer> list = new ArrayList<>();
		list.add(10);
		list.add(20);
		list.add(30);
		list.add(40);
		list.add(50);
		list.add(60);
		list.add(70);
			
		for(Integer i : list) {
			System.out.println(i);
		}
		
		System.out.println();
		System.out.println("--람다식으로 표현--");
		list.forEach(n -> { // forEach가 변형 for문과 같은 의미
			System.out.println(n);
		});
		
		
		
		Consumer<Integer> method01 = (n) -> {
			System.out.print(n+" ");
		};
		
		System.out.println("Consumer를 활용한 출력");
		list.forEach(method01);
		
		
	}

}
