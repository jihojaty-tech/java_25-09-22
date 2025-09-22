package day06;

import java.util.Arrays;
import java.util.Scanner;

public class MultiArray03 {

	public static void main(String[] args) {
		// 성적표
		/* 테스트 참가인원 3명이 국어영어수학 점수를 받아서 합계 평균을 출력
		 * 이름 	국어 	영어 	수학		합계		평균		등수 \t
		 * hong  89      86      75		00		00		00
		 * hong  89      86      75		00		00		00
		 * hong  89      86      75		00		00		00
		 * */
		
		Scanner sc = new Scanner(System.in);
		System.out.println("테스트 참가인원을 입력하세요 =>");
		int user = sc.nextInt(); //참가인원 사용자로 부터 입력
		String[] name = new String[user]; //이름 넣을 변수
				name[0]="철수";
				name[1]="영희";
				name[2]="민수";
				
		int[][] num = new int[user][3]; //점수 구하는 배열 //과목은 3개 고정 user 만큼 배열증가 및 감소
		int[] sum = new int[user]; //합계구하는 배열
		int[] rank = new int[user]; // 등수 구하는 배열
		// 1번째 필수적으로 들어가는 것들 출력
		System.out.println("이름\t" + "국어\t" + "영어\t" + "수학\t"+ "합계\t" + "평균\t" + "등수");
		for(int i = 0; i < num.length; i++) {
			for(int j = 0; j < num[i].length; j++) { //num[0]의 length는 3개 num의 배열만큼 생성 
				//num의 length가 5개고 num[0]의 length는 3이기 때문에 여기서 num[i]가 맞음
				num[i][j] = (int)(Math.random()*100)+1; //국영수 랜덤값으로 점수 지정
				sum[i] += num[i][j]; // 점수합계
			}
		}
		for(int i = 0; i< num.length; i++) {
			System.out.print(name[i]+ "\t"); // 배열로 이름넣기
		rank[i]=1; //등수를 1등부터 시작
		for(int j = 0; j< num[i].length; j++) {
			System.out.print(num[i][j] + "\t"); //배열로 점수넣기
		}
		for(int j = 0; j< num.length; j++) {
			if(sum[i] < sum[j]) {
				rank[i]++; // sum[0]부터 끝까지 비교해서 만약 그 다음것이 높다면 등수를 하나 높인다
			}			
		}
		// j는 i가 0일때 계속 돌아가기 때문에 for문 j밖 i안에서 선언
		System.out.printf("%d\t%.2f\t", sum[i], (double)sum[i] / 3);//%.2f넣어서 소수 2자리까지만 출력
		//for문 j안으로 들어가면 rank++되고 찍히고 rank++되고 찍히고 반복해서 밖에서 출력
		System.out.print(" "+rank[i]); 
		System.out.println(); // 철수 30 90 48 168 00 1 이러고 나서 띄우고 영희~~하는 용도
		}

		
		
		
		
		
		
		
		
		
		
		
		
		

	}

}
