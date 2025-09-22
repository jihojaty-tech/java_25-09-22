package day02;

import java.util.Scanner;

public class Exam01 {

	public static void main(String[] args) {
		// 카페에 제출
		/* 정수 2개와 연산자 1개를 입력 받아 두 정수를 연산자로 연산결과를 출력
		 * + - * / % 를 제외한 다른 종류의 특수문자가 들어오면 잘못된 연산자로 출력
		 * ex) 2 3 + => 2 + 3 = 5
		 * ex) 3 2 - => 3 - 2 = 1
		 * ex) 3 2 ! => 잘못된 연산자
		 * ex) 2 0 + => 2 + 0 = 2
		 * ex) 2 0 / => 0으로 나눌 수 없습니다. / % => 피연산자가 0일 수 없음\
		 * String 클래스는 == 로 비교할 수 없다
		 * */
		
//		Scanner sc = new Scanner(System.in);
//		System.out.print("첫 번째 정수 입력 : ");
//		int num1 = sc.nextInt();
//		System.out.print("두 번째 정수 입력 : ");
//		int num2 = sc.nextInt();
//		System.out.print("연산자 입력 : ");
//		String str = sc.next();
//		
//		switch(str) {
//		case "+" : 
//			System.out.println(num1 + str + num2 + " = "+ (num1 - num2));
//			break;
//		case "-" :
//			System.out.println(num1 + str + num2 + " = "+ (num1 - num2));
//			break;
//		case "*" :
//			System.out.println(num1 + str + num2 + " = "+ (num1 * num2));
//			break;
//		case "/" :
//			if(num1 != 0 && num2 != 0)
//			System.out.println(num1 + str + num2 + " = "+ (num1 /num2));
//			break;
//		case "%" :
//			if(num1 != 0 && num2 != 0)
//				System.out.println(num1 + str + num2 + " = "+ (num1 % num2));
//			break;
//			default : System.out.println("잘못된 연산자");
//		}
		
		 // ch를 정수로 인식하기에 앞에 ""를 붙혀서 문자로 만들어서 출력해야함
		
//		switch(op) {
//		case "+" : 
//			System.out.println(num1 + op + num2 + "=" + (num1 + num2));
//			break;
//		case "-" : 
//			System.out.println(num1 + op + num2 + "=" + (num1 - num2));
//			break;
//		case "*" : 
//			System.out.println(num1 + op + num2 + "=" + (num1 * num2));
//			break;
//		case "/" : 
//			if(num2 == 0) {
//				System.out.println("0으로 나눌 수 없습니다.");
//			} else {
//				System.out.println(num1 + op + num2 + "=" + ((double)num1 / num2));
//			}
//			break;
//		case "%" : 
//			if(num2 == 0) {
//				System.out.println("0으로 나눌 수 없습니다.");
//			} else {
//				System.out.println(num1 + op + num2 + "=" + ((double)num1 % num2));	
//			}
//			break;
//			default : 
//				System.out.println("잘못된 연산자입니다");
//			
//		}
		
		
		// 미리 0으로 나눌수 없는 부분 빼기
		// char ==로 비교 가능 String은 equals()메서드로 같은지 확인가능
		// equals는 객체가 정수한테 쓰는 == 처럼 같은 의미인지 확인 할때 사용
		// 객체는 == 을 하면 주소를 비교하기때문에 의미가 같은지는 확인이 불가능
		Scanner sc = new Scanner(System.in);
		System.out.println("정수 2개와 연산자를 순서대로 입력 : ex)2,3,+");
		
		int num1 = sc.nextInt();
		int num2 = sc.nextInt();
		String op = sc.next();
		
		char ch = sc.next().charAt(0); // char를 입력으로 쓰려면 이렇게 해야함 
		//char 를 쓰면 ' '이어야 함
		
		switch(ch) {
			case '+': System.out.println("" + num1 + ch + num2 + "=" + (num1 + num2));
		}
		
		if((ch == '/' || ch == '%') && num2 == 0 ) {
			
		}
		
		if(op.equals("/") || op.equals("%") && num2 == 0) {
			System.out.println("0으로 나눌 수 없습니다");
			
		}else {
		switch(op) {
		case "+" : 
			System.out.println(num1 + op + num2 + "=" + (num1 + num2));
			break;
		case "-" : 
			System.out.println(num1 + op + num2 + "=" + (num1 - num2));
			break;
		case "*" : 
			System.out.println(num1 + op + num2 + "=" + (num1 * num2));
			break;
		case "/" : 
				System.out.println(num1 + op + num2 + "=" + ((double)num1 / num2));
			
			break;
		case "%" : 
				System.out.println(num1 + op + num2 + "=" + ((double)num1 % num2));	
			break;
			default : 
				System.out.println("잘못된 연산자입니다");
		}
		}
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	}

	}


