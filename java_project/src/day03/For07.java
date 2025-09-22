package day03;

import java.util.Scanner;

public class For07 {

	public static void main(String[] args) {
		// 숫자를 입력받아 그 수가 소수인지 아닌지 출력
		
		Scanner sc = new Scanner(System.in);
		System.out.println("숫자를 입력해주세요 : ");
//		int num = sc.nextInt();
//		
//			int count = 0; // 약수의 개수를 받는 변수
//			for(int j = 2; j < num; j++) { //입력받은 숫자까지 j를 2부터 나누는 for문
//				if(num % j == 0) { // 입력받은 수와 j를 2부터 입력받은 수까지 나눴을때 나머지가 없으면 개숫를 받음
//					count++;					
//				}
//			}
//			if(count == 0) {
//				System.out.println("소수입니다.");
//			} else {
//				System.out.println("소수가 아닙니다.");
//			}
			
		int num = sc.nextInt();
		int cnt = 0;
		for(int i = 2; i < num; i++) {
			if(num % i == 0) {
				System.out.println("소수가 아닙니다");
				return;
				
			}
		}
		System.out.println("소수입니다");
		
//			if(cnt == 2) {
//				System.out.println("소수입니다");
//			}else {
//				System.out.println("소수가 아닙니다");
//			}
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
		}

	

}
