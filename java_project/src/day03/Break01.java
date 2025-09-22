package day03;

import java.util.Scanner;

public class Break01 {

	public static void main(String[] args) {
		// break; 반복문을 빠져나오게 하는 키워드
		/* 반복문에서 조건문(if)을 동반하여 조건이 맞을 때 반복문을 벗어나게 하는 역할
		 * for , while , do~while 모든 반복문에서 사용 가능
		 * 
		 * continue : pass,skip 개념
		 * */
		
		
		for(int i =1; i <= 10; i++) {
			if(i ==5) {
				continue; // 조건에 맞다면 pass,skip
			}
			System.out.println(i);
		}
		System.out.println("------------------");
		
		// break와 continue의 차이
		
		for(int i =1; i <= 10; i++) {
			if(i ==5) {
				break; // 조건에 맞다면 반복문 벗어나기
			}
			System.out.println(i);
		}
		
		System.out.println("------------------");
		// 1~10까지 짝수만 출력
		// 홀수면 continue;
		
		
		for(int i =1; i <=10; i++) {
			if(i % 2 != 0) {
				continue;
			}
			System.out.println(i);
		}
		
		
		System.out.println("------------------");
		// 한 글자를 입력 받아 그 한 글자를 출력
		// 자료형을 char로 입력받기 힌트) sc.next().charAt(0); 
		// 'y' 를 입력받으면 종료
		
		
		Scanner sc = new Scanner(System.in);
		System.out.println("한 글자를 입력해주세요");
		
		for(;;) {
			System.out.print("글자 입력 : ");
			char ch = sc.next().charAt(0);
			if(ch =='y') {
				System.out.println("어!! y적었네? 종료~!");
				break;
			}
		}
		
		// 반복문이 중첩일 경우 break; 는 나를 감싸고 있는
		// 가장 안쪽 for문을 벗어남
		// 반복에 이름을 줄 수 있음
		
		int i = 0 , j = 0 , k = 0;
		a : for(;;) {
			i++;
			for(;;) {
				j++;
				for(;;) {
					k++;
					System.out.println("i : " + i + " j : " + j + " k : " + k);
					if(k == 10) {
						break a;
					}
				}
			}
		}
		
		
		
		
		
		
	}

}
