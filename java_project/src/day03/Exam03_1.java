package day03;

import java.util.Scanner;

public class Exam03_1 {

	public static void main(String[] args) {
		/* --- menu ---
		 * 1. + | 2. - | 3. * | 4. / | 5. % | 6. 종료
		 * 1번을 선택시 두 수를 입력해주세요. => 3 2 / menu = 1
		 * menu = 1 => 3 2 => 3 + 2 = 5
		 * menu = 2 => 3 2 => 3 - 2 = 5
		 * menu = 4 => 3 0 => 3 / 0 = num2를 다시 입력해주세요
		 * menu = 5 => 3 0 => 3 % 0 = num2를 다시 입력해주세요
		 * */
		
		Scanner sc = new Scanner(System.in);
		
		int menu = 0;
		do {
			System.out.println("----menu----");
			System.out.println("1. + | 2. - | 3. * | 4. / | 5. % | 6. 종료");
			System.out.print("선택 : ");
			menu = sc.nextInt();
			
			if(menu == 6) {
				System.out.println("종료합니다");
				break;
			}
			
			System.out.println("두 숫자를 입력해주세요 : ");
			int num1 = sc.nextInt();
			int num2 = sc.nextInt();
			
			while(num2 == 0 && (menu == 4 || menu == 5)) {
				System.out.println("피연산자가 0입니다");
				System.out.print("num2를 다시 입력해주세요 : ");
				// continue; //밑에 switch를 넘기고 메뉴로 바로 실행 하고 싶다면 실행
				num2 = sc.nextInt();
			}
			
			switch(menu) {
			case 1 : 
				System.out.println(num1 + "+" + num2 + "=" + (num1 + num2));
				break;
			case 2 : 
				System.out.println(num1 + "-" + num2 + "=" + (num1 - num2));
				break;

			case 3 : 
				System.out.println(num1 + "*" + num2 + "=" + (num1 * num2));
				break;	
			case 4 : 
				System.out.println(num1 + "/" + num2 + "=" + ((double)num1 / num2));
				break;
			case 5 : 
			    System.out.println(num1 + "%" + num2 + "=" + (num1 % num2));
				break;
			default : 
				System.out.println("잘못된 입력입니다"); 
				break;
			}
					
		}while(menu != 6);
		

	}

}
