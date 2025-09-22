package day02;

import java.util.Scanner;

public class If01 {

	public static void main(String[] args) {
		// 조건문 : if,switch
		// if(조건식) { true일때 실행; }
		// 실행문이 한 줄이면 중괄호 생략 가능
		// 실행문이 두 줄 이상이면 반드시 중괄호 있어야 함
//		
//		Scanner sc = new Scanner(System.in);
//		System.out.println("숫자 입력 >");
// 	    int num = sc.nextInt();
////		
////		if(num % 2 == 0) {
////			System.out.println(num + "는 짝수");
////		} else {
////			System.out.println(num + "은 홀수");
////		}
////		
//		if(num == 0) {
//			System.out.println(num + "은 0");
//			
//		} else if (num % 2 == 0){
//			System.out.println(num + "는 짝수");
//		} else {
//			System.out.println(num + "은 홀수");
//		}
		
		// 나이를 입력 받아 어린이(13세까지) / 청소년(19세까지) / 성인 분류(20세 이상)
		
		Scanner sc = new Scanner(System.in);
		System.out.print("나이입력 : ");
		int age = sc.nextInt();
		
		if(age >= 20) {
			System.out.println("성인");
		} else if(age <= 19 && age >= 14) {
			System.out.println("청소년");
		} else if(age <= 13 && age >= 1){
			System.out.println("어린이");
		} else {
			System.out.println("잘못된 입력");
		}
		
		
		
		

	}

}
