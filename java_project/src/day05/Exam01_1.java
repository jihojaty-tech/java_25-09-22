package day05;

import java.util.Arrays;
import java.util.Scanner;

public class Exam01_1 {

	public static void main(String[] args) {
		// comNum을 중복없이 생성(랜덤)

		int[] comNum = new int[3];
		int[] userNum = new int[3];
		
		Scanner sc = new Scanner(System.in);
		for(int i = 0; i < comNum.length; i++) {
			comNum[i] = (int)(Math.random()*10);
			for(int j = 0; j < i; j++) {
				if(comNum[i] == comNum[j]) {
					i--;
				}
			}
		}
		System.out.println(Arrays.toString(comNum));
		
		// userNum을 String으로 받아서 배열로 split으로 나눠서 저장
		// 숫자로 변환하여 저장
		
		while(true) {
			//userNum 입력
			System.out.println("숫자 입력 : ");
			String myNum = sc.next();
			//한 글자씩 나눠서 배열에 저장
			String[] myNumstr = myNum.split(""); //한글자씩 잘라 배열로 리턴
			for(int i = 0; i < myNumstr.length; i++) {
				//문자를 숫자로 변환
				userNum[i] = Integer.parseInt(myNumstr[i]);
			}
			System.out.println(Arrays.toString(userNum));
			
			//비교
			int stk = 0,ball=0;
			
			for(int i = 0; i < comNum.length; i++) {
				for(int j = 0; j < userNum.length; j++) {
					if(comNum[i] == userNum[j] && i == j) { //값도 같고 위치도 같다면 스트라이크 하나 증가
						stk++; 
					} else if(comNum[i] ==userNum[j] && i !=j) { //값만 같다면 
						ball++;
					}
				}
			}
			//출력
			if (stk ==0 && ball ==0) {
				System.out.println("out");
			}else {
				System.out.println("> "+stk + "s "+ ball +"b");
			}
			if(stk ==3) {
				System.out.println("정답");
				break;
			}
		}
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		

	}

}
