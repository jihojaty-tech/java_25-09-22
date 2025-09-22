package day02;

import java.util.Scanner;

public class Exam02 {
	public static void main(String[] args) {
		// 태어난 년도를 입력받아 어린이(13세 이하), 청소년 (19세 이하), 어른 (20세 이상)
		// 어린이 5000원 , 청소년 7000원, 어른 10000원 입장료를 출력
		// ex) 2017 입력 => 9세 어린이입니다. 입장료는 5000원입니다.
		// 태어난 년도를 기준으로 나이를 구해야함 . 2025 - 2017
		
		Scanner sc = new Scanner(System.in);
		
		System.out.print("태어난 년도를 입력하세요 : ");
		int birthYear = sc.nextInt();
		int age = 2025 - birthYear+1 ;
		
		if(age > 0 && age < 14 ) {
			System.out.println(age + "세 어린이입니다. 입장료는 5000원 입니다.");
		} else if(age > 13 && age < 20 ) {
			System.out.println(age + "세 청소년입니다. 입장료는 7000원 입니다.");
		} else if(age > 19) {
			System.out.println(age + "세 성인입니다. 입장료는 10000원 입니다.");
		} else {
			System.out.println("잘못 입력하셨습니다");
		}
		
		
	}

}
