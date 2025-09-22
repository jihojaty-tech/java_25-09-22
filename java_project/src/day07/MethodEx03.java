package day07;

public class MethodEx03 {

	// 1. 배열을 매개변수로 받아 랜덤수를 채워주는 메서드
	// 1-1. 중복 확인 메서드
	
	public void randomNum(int[] arr) {
		for(int i = 0; i < arr.length; i++) {	
			arr[i] = (int)(Math.random()*45)+1;
			for(int j = 0; j < i; j++) {
				if(arr[i] == arr[j]) {
					i--;
				}
			}
		}
	}
	
	// 2. 배열을 출력하는 메서드
	// user : 1 2 3 4 5 6
	// 당첨번호: 1 2 3 4 5 6 [7]
	public void printArr(int[] arr) {
//		System.out.print("❣💕❣💕");
		for(int i = 0; i < 6; i++) { 
			System.out.print(arr[i]+" ");
		}
		if(arr.length == 7) {
			System.out.print("["+ arr[6]+"]");
		}
//		System.out.print(">>");
		System.out.println();
	}
	
	// 3. 당첨을 확인하는 메서드
	public void result(int[]user , int[] lotto) {
		int count = 0;
		for(int i = 0; i < user.length; i++) {
			for(int j = 0; j< lotto.length-1; j++) {
				if(user[i] == lotto[j]) {
					count ++;
				}
			}
			if(count == 5 && user[i] == lotto[6]) {
				System.out.println("(☞ﾟヮﾟ)☞2등 당첨☜(ﾟヮﾟ☜)");
			}
		}
		switch(count) {
		case 1 : case 2 : 
			System.out.println("꽝~ ಠ_ಠ");
			break;
		case 3 : 
			System.out.println("5등 당첨!(⌐■_■)");
			break;
		case 4 : 
			System.out.println("4등 당첨!(●'◡'●)");
			break;
		case 5 : 
			System.out.println("3등 당첨!╰(*°▽°*)╯");
			break;
		case 6 : 
			System.out.println("<< ❤1등 당첨!!❤>>");
			break;
			default : System.out.println("꽝~ ಠ_ಠ");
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
		
		MethodEx03 me3 = new MethodEx03();
		
		me3.randomNum(user);
		me3.randomNum(lotto);
		System.out.print("user : ");
		me3.printArr(user);
		System.out.print("당첨번호 : ");		
		me3.printArr(lotto);
		me3.result(user, lotto);

		 
	}

}
