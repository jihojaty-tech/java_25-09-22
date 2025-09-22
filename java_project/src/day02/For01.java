package day02;

public class For01 {

	public static void main(String[] args) {
		// 반복문 : 규칙적인 작업을 반복적으로 할 때 사용하는 문법
		/* for,while,do~while
		 * for,while 동작 방식이 같음
		 * =>조건에 맞지 않으면 한 번도 실행되지 않을 수도 있음
		 * do~while
		 * =>조건에 맞지 않아도 무조건 1번은 실행함
		 * 
		 * 조건식에 맞으면 실행
		 * for(1.초기값; 2.조건식; 4.증감식) {
		 *  3.실행문;
		 *  }
		 *  초기화 : 실행문을 반복하기 위한 변수를 초기화, 처음 한번만 실행 => 생략가능
		 *  조건식 : 반복을 결정하는 식 (true => 반복) => 생략가능
		 *  증감식 : 조건식에서 사용할 변수를 증가 / 감소시켜 반복횟수를 조절 => 생략가능
		 *  for문의 범위는 for부터 시작
		 * */
//		
//		int i = 0;
//		for(int i = 0; i < 10; i++) {
//			System.out.println("Hello~!!");
//			System.out.println(i);
//		}
		
		System.out.println("----------------------");
		// i++ 은 i = i + 1 과 같다
		// i가 짝수인 수만 출력
		
		for(int i = 0; i < 10; i++) {
			if(i % 2== 0) {
		}
				System.out.println(i);
			}
		System.out.println("----------------------");
		
		//1부터 10까지 출력
		
		for(int i = 1; i <= 10; i++) {
			System.out.println(i);
		}
		System.out.println("----------------------");
		
		// 1부터 10까지의 합계 출력
		// 기본 자료형 8가지는 무조건 초기화 되어야만 사용가능
		
    	int sum = 0; // sum 변수가 밖에 나와있어서 for문 안에서 i만큼 증가 한 값이 for문 밖에서도 살아있음
		for(int i = 1; i <= 10; i++) {
			sum += i;
			System.out.println(i);
//			System.out.println(sum); //여기에 출력을 넣으면 sum 에 i만큼 증가한 과정을 다 찍어냄
		} 
		System.out.println(sum);
		
		System.out.println("----------------------");
		
		// 1부터 10까지의 짝수합/홀수합
		
//		int num = 0;
//		int num1 = 0;
//		for(int i = 1; i <= 10; i++) {
//			if(i % 2 == 0) {
//				num += i;		
//			} else {
//				num1 += i;
//			}
//		}
//		System.out.println("짝수의 합은 :" + num);
//		System.out.println("홀수의 합은 :" + num1);
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		

	}

}
