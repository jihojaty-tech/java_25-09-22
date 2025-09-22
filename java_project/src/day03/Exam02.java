package day03;

import java.util.Scanner;

public class Exam02 {

	public static void main(String[] args) {
		// up/down 게임
		/* 1~50까지의 랜덤수 하나를 생성
		 * 유저가 맞추는 게임
		 * ex) 컴퓨터가 랜덤수를 생성했습니다
		 * 입력> 20 up!
		 * 입력> 30 down!
		 * 입력> 25 down!
		 * 입력> 23 정답!! 종료 
		 * 
		 * 랜덤수 > 유저수 up!!
		 * 랜덤수 < 유저수 down!!
		 * 랜덤수 = 유저수 정답!!
		 * 
		 * */

        // +5회 안에 맞춰야함
		// 5회가 넘어가면 횟수제한 실패!!

Scanner sc = new Scanner(System.in);
System.out.println("컴퓨터가 랜덤 수를 생성했습니다");		
int comNum = (int)(Math.random()*50)+1; // 컴퓨터 랜덤생성 변수
int userNum = 0; //입력받는 변수
int count = 0; //횟수체크 변수

while(true) {
	System.out.print("입력 : ");
	userNum = sc.nextInt();
	count++;
	if(count == 5) { 
		System.out.println("횟수 제한 실패!");
		break;
	}else {
	}if(userNum > comNum) {
		System.out.println(userNum + " down!");
	}else if(userNum < comNum){
		System.out.println(userNum + " up!");
	} if(userNum == comNum) {
		System.out.println(userNum+" 정답!!");
	}
}

// 강사님 정답


//int random = (int)(Math.random()*50)+1;
//System.out.println("컴퓨터가 랜덤 수를 생성했습니다");
//
//while(true) {
//	System.out.print("입력 : ");
//	int num = sc.nextInt();
//	if(num == random) {
//		System.out.println(userNum+" 정답!!");
//		break;
//	}if(num > random) {
//		System.out.println(userNum + " down!");
//	}else{
//		System.out.println(userNum + " up!");
//	}
//}

	}

}
