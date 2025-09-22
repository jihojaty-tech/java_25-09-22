package day05;

import java.util.Arrays;
import java.util.Scanner;

public class Exam01 {

	public static void main(String[] args) {
		/* 야구게임
		 * 컴퓨터가 랜덤으로 3자리의 숫자를 생성
		 * (각 자리의 수는 0~9)(중복 불가능)
		 * => 배열로 저장(랜덤)(중복 불가능)
		 * 유저가 3자리를 맞추는 게임
		 * 자리와 숫자가 같이 일치하면 strike
		 * 자리는 불일치 숫자만 일치하면 ball
		 * 자리도 숫자도 안 맞으면 out
		 * 
		 * ex) com :  1 2 3
		 * user : 1 5 9  => 1s
		 * user : 2 5 8 => 1b
		 * user : 7 8 9 => out
		 * user : 1 9 5 => 1s
		 * user : 1 2 8 => 2s
		 * user : 1 3 2 => 1s 2b
		 * user : 1 2 3 => 정답
		 * */
		Scanner sc = new Scanner(System.in);
		System.out.println("게임시작");
		
		int[] comNum = new int[3];
		int[] userNum = new int[3];
		

			for(int i = 0; i < comNum.length; i++) { // 랜덤함수 // 겹치면 다시 i--해서 랜덤수 재생성
				comNum[i] = (int)(Math.random()*10);
				for(int j = 0; j < i; j++) {
				if(comNum[i] == comNum[j]) {
					i--;
			}
			}
			}
				while(true) {
					int strike = 0; //스트라이크 담을 변수
					int ball = 0; //볼 담을 변수
					for(int i = 0; i < userNum.length; i++) { //사용자 입력
						System.out.println("숫자를 차례대로 입력 :");
						userNum[i] = sc.nextInt();
						for(int j = 0; j < i; j++) {
							if(userNum[i] == userNum[j]) {
								System.out.println("숫자가 중복되었습니다 다시 입력해주세요");
								i--;
							}
								
						}
					}
					
					
					for(int i = 0; i < comNum.length; i++) { //같은 자리 숫자도 같으면 스트라이크 추가
						if(comNum[i] == userNum[i]) {
							strike++;
						} else {
							for(int j = 0; j< userNum.length; j++) { // 
								if(comNum[i] == userNum[j]) {
									ball++;
								}
							}
						}
					}
					System.out.print(strike + " strike ");
					System.out.println(ball + " ball ");
					
					if(strike == 0 && ball ==0) {
						System.out.println("out");
					} 
					if(strike==3) {
						System.out.println("정답!"); 
						break;
					}
					
				}
		
		
	}

}
