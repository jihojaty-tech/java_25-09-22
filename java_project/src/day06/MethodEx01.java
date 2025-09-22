package day06;

import java.util.Scanner;

public class MethodEx01 {

	public static void main(String[] args) {
		/* 계산기 만들기
		 *  --menu--
		 *  1.덧셈 | 2.뺄셈 | 3.곱셈 | 4.나누기 | 5.몫
		 *  >> 메뉴선택 > 1
		 *  >> 숫자 입력(두 정수) > 1 5
		 *  >> 결과 : 1 + 5 = 6
		 *  
		 *  덧셈,뺄셈,곱셈,나눗셈,나머지는 Method03에서 만든 메서드를 호출
		 *  */
		
		Scanner sc = new Scanner(System.in);
		
		Method03 m3 = new Method03(); // Method03 호출
		
		int menu = 0; // 메뉴 선택 
		int num = 0 , num1 = 0; // 숫자 입력 
		
		do {
			System.out.println("---menu---");
			System.out.println("1.덧셈 | 2.뺄셈 | 3.곱셈 | 4.나눗셈 | 5.나머지 | 6. 종료");
			System.out.print(">> 메뉴선택 > ");
			menu = sc.nextInt();
			switch(menu) {
			case 1 : 
				System.out.println("덧셈을 선택하셨습니다.");
				break;
			case 2 : 
				System.out.println("뺄셈을 선택하셨습니다.");
				break;
			case 3 : 
				System.out.println("곱셈을 선택하셨습니다.");
				break;
			case 4 : 
				System.out.println("나눗셈을 선택하셨습니다.");
				break;
			case 5 : 
				System.out.println("나머지를 선택하셨습니다.");
				break;
			case 6 :
				System.out.println("종료합니다");
				continue;
				default : System.out.println("잘못 입력하셨습니다");
				continue;
			}
			System.out.print("첫 번째 숫자 입력 > ");
			num = sc.nextInt();
			System.out.print("두 번째 숫자 입력 > ");
			num1 = sc.nextInt();
			
			
			double div = m3.div(num, num1);
			int mod = m3.mod(num, num1);
			if(menu == 4 || menu ==5 && div == -99999999 || mod == -99999999) {
				System.out.println("0으로 나눌 수 없습니다 다시 입력해주세요");
				System.out.print("첫 번째 숫자 입력 > ");
				num = sc.nextInt();
				System.out.print("두 번째 숫자 입력 > ");
				num1 = sc.nextInt();
			}
			
			switch(menu) {
			case 1 : 
				int sum = m3.sum(num, num1);
				System.out.println("결과 : "+ num + " + " + num1 + " = " +sum); break;
			case 2 :
				int sub = m3.sub(num, num1);
				System.out.println("결과 : "+ num + " - " + num1 + " = " +sub); break;
			case 3 : 
				int mul = m3.mul(num, num1);
				System.out.println("결과 : "+ num + " * " + num1 + " = " +mul); break;
			case 4 : 
				div = m3.div(num, num1);
			System.out.println("결과 : "+ num + " / " + num1 + " = " +div); 
			break;
			case 5 :
				m3.mod(num, num1);
				System.out.println("결과 : "+ num + " % " + num1 + " = " +mod); 
				break;
			}
			
		} while(menu != 6);

		
		
	}

}
