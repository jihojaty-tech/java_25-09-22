package bank;

import java.util.Scanner;

public class BankMain {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		BankController bc = new BankController();
		
		bc.addBank();
		
		bc.addCustomer();
		try {
			bc.myBank(sc);
		} catch (Exception e) {
			// TODO: handle exception
		}
		
		
		while(true) {
			System.out.println("1.입금||2.출금||3.송금||4.거래내역출력||5.종료");
			System.out.println("메뉴선택 : ");
			int menu = sc.nextInt();
			
			switch(menu) {
			case 1 :
				bc.deposit(sc);
				break;
			case 2 :
				bc.withdraw(sc);
				break;
			case 3 :
				bc.transfer(sc);
			case 4 :
				bc.accountPrint(sc);
				break;
			case 5 :
				System.out.println("종료합니다");
				return;
				default : 
					System.out.println("잘못된 선택입니다.");
			}
		}
		
		
		
		
		
		
		
	}
	
}
