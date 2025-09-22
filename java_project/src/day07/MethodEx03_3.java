package day07;

public class MethodEx03_3 {
	
		// 1. 배열을 받아 배열을 출력하는 메서드
		// 매개변수 : 배열 => int[] arr
		// 출력해야 되서 리턴 타입 void
	public void randomArray(int[] arr) {
		int cnt = 0;
		while(cnt < arr.length) {
			int random = (int)(Math.random()*45)+1;
			if(!isContains(arr,random)) {
				arr[cnt] = random;
				cnt++;
			}
		}
		
	}
	
	// 1-1. 중복 확인 메서드
	// 배열과 랜덤값을 매개변수로 받아 배열에 랜덤값이 존재하면 true/false
	// 매개변수 : 배열,랜덤값 => int[] arr, int random
	// 리턴타입 : boolean
	public boolean isContains(int[] arr , int random) {
		for(int i = 0; i < arr.length; i++) {
			if(arr[i] == random) {
				return true;
			}
		}
		return false;
	}

		// 2. 배열을 출력하는 메서드
		// user : 1 2 3 4 5 6
		// 당첨번호: 1 2 3 4 5 6 [7]
	public void printArray(int[] arr) {
		for(int i = 0; i < 6; i++) {
			System.out.print(arr[i] + " ");
		}
		if(arr.length == 7) {
			System.out.print("[" + arr[arr.length-1]+"]");
		}
		System.out.println();
	}
	
	// 3. 당첨을 확인하는 메서드
	// 매개변수 : 배열 2개 => int[] user , int[] lotto
	public void lottoRank(int[] user , int[] lotto) {
		// user / lotto 의 위치가 바뀌어서 들어온다면
		if(user.length >= lotto.length) {
			System.out.println("배열이 잘못되었습니다");
			return;
		}
		int count = 0; // 일치하는 횟수 ( 보너스 제외)
		for(int i = 0; i < user.length; i++) {
			if(isContains(user,lotto[i])) { 
				count++; //포함하고 있다면
			}
		}
		
		int bonus = lotto[lotto.length-1];
		
		switch(count) {
		case 6 : 
			System.out.println("축~!! 1등!!!!");
		    break;
		case 5 :
			if(isContains(user,bonus)) {
				System.out.println("축~!! 2등!!!!");
			} else {
				System.out.println("축~!! 3등!!!!");
			}
			break;
		case 4 :
			System.out.println("축~!! 4등!!!!");
		    break;
		case 3 :
			System.out.println("축~!! 5등!!!!");
		    break;
			default :
				System.out.println("꽝~~!");
		}
	}
	public static void main(String[] args) {
		/* 로또 번호 생성
		 * 1~45까지 중 6개 번호를 랜덤으로 생성 (자동)
		 * 당첨 번호 7개 (기본6개 + 보너스 1개)
		 * 
		 * 당첨번호와 유저 번호를 비교하여 등수 추출
		 * 6개 일치 : 1등(보너스제외)
		 * 5개 일치 + 보너스 일치 : 2등
		 * 5개 일치 : 3등
		 * 4개 일치 : 4등
		 * 3개 일치 : 5등
		 * 나머지 꽝!
		 * */
		
		int[] user = new int[6]; // 사용자 번호 배열
		int[] lotto = new int[7]; //당첨번호 배열
		
		MethodEx03_3 me3_3 = new MethodEx03_3();
		
		me3_3.randomArray(user);
		me3_3.randomArray(lotto);
		
		//출력
		System.out.print("내 번호 : ");
		me3_3.printArray(user);
		System.out.print("당첨 번호 : ");
		me3_3.printArray(lotto);
		
		me3_3.lottoRank(user, lotto);

	}

}
