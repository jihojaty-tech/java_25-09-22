package day04;

import java.util.Scanner;

public class Exam01 {

	public static void main(String[] args) {
		// 가위바위보 게임
		/* 컴퓨터와 유저가 가위바위보 게임을 진행
		 * 가위 = 0, 바위 = 1, 보 = 2 // String을 정수형으로 변환 후 비교
		 * 컴퓨터도 랜덤으로 0,1,2 중 선택 //랜덤함수이용
		 * ex)
		 * com = 0 / me = 0
		 * com(가위) / me(가위) => 무승부 // 0==가위 라는걸 대입
		 * com = 0 / me = 2
		 * com(가위) / me(보) => me 패배!!
		 * 
		 * 그만할때 까지 계속 //반복문 
		 * 
		 * */
		Scanner sc = new Scanner(System.in);
		
		String choice[] = {"가위","바위","보"};
		int com = 0; //com이 가지는 변수
		int user = 0; //user가 가지는 변수
		
		System.out.println("게임을 시작하겠습니다~!@");
		while(true) {
			com = (int)(Math.random()*3);
			System.out.println("종료 하려면 3을 입력하세요.");
			System.out.println("안내면 진거 ! 가위(0) 바위(1) 보(2) :");
			user = sc.nextInt();
			if(user == 3) {
				System.out.println("종료");
				break;
			}
			String r = "";
			if(com == user) {
				r="무승부!";
			}else {
				// 가위 0
				if(user==0 ) {
					r = com==2 ? "승" : "패";
				}else if(user == 1) {
					r = com==0? "승" : "패";
				}else if(user == 2) {
					r = com ==1 ? "승" : "패";
				}
				
			}
			System.out.println("컴퓨터 : " + choice[com] + " / 나 : " + choice[user]+" => "+r);
			System.out.println();
		}
		
//			System.out.println("컴퓨터 : " + choice[com] + " / 나 : " + choice[user]);
//			if(com == user) {
//				System.out.println("무승부!");
//			} else if(com == 0 && user ==2) {
//				System.out.println("컴퓨터 : " + com + " 나 : " + user);
//				System.out.println("패배!");
//			} else if (com == 1 && user == 2) {
//				System.out.println("컴퓨터 : " + com + " 나 : " + user);
//				System.out.println("승리!!");
//			} else if(com == 2 && user == 0) {
//				System.out.println("컴퓨터 : " + com + " 나 : " + user);
//				System.out.println("승리!!");
//			} else if(com == 1 && user == 0){
//				System.out.println("컴퓨터 : " + com + " 나 : " + user);
//				System.out.println("패배!");
//			}else if(com ==2 && user == 1) {
//				System.out.println("컴퓨터 : " + com + " 나 : " + user);
//				System.out.println("패배!");
//			}else if(com ==0 && user == 1) {
//				System.out.println("컴퓨터 : " + com + " 나 : " + user);
//				System.out.println("승리!!");
//			} 
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		

	}

}
