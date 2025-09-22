 package day03;

public class Exam01 {

	public static void main(String[] args) {
		// 소수 : 약수가 1과 나 외엔 없는 수
		// 범위는 2~100까지
		// ex) 3 5 7 11 13
		// 소수만 출력
		
		
		// 약수의 개수를 확인해야 하는 숫자(2~100)가 많기 때문에 반복문
		
		for(int i = 2; i <= 100; i++) {
			//num의 역할을 하는 수 i(약수를 구해야 하는 수)
			int cnt = 0;
			for(int j = 1; j <= i; j++) {
				if(i % j == 0) {
					cnt++; // 약수의 개수를 세어 저장
				}
			}
			//해당 약수 개수가 2개인지 확인
			if(cnt == 2) {
				System.out.println(i);
			}
		}
		
		
		
//		for (int i =2; i <= 100; i++) { // i % j == 0 이 나와야 하기 때문에 i부터 2 넣고 for문 선언
//			int num = 0; //
//			// for문 밖에 사용하면 for문 나오면서 0으로 초기화되기때문에 변수를 for문 안에 넣기
//			for(int j =1; j <= 100; j++) { // i % j == 0 이니까 j는 1을 넣고 for문 선언
//				if (i % j == 0) { // 소수여야하기에 i % j ==0 일때만 실행되게 if문 선언
//					num++;
//				}	
//			}
//			if(num==2) {
//				System.out.println(i);
//			}
//			
//		}        
		
		
	}

}
