package bank;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class BankController {
	private List<Bank> bank = new ArrayList<>();
	private Customer myBank;
	
	public void addBank() {
		bank.add(new Bank("우리은행"));
		bank.add(new Bank("신한은행"));
	}
	
	public void addCustomer() {
		bank.get(0).addCustomer(new Customer(bank.get(0).getBankName(), "홍길동", "1001", 50000)); // 우리은행
		bank.get(0).addCustomer(new Customer(bank.get(0).getBankName(), "신형만", "1002", 12000)); // 우리은행
		bank.get(0).addCustomer(new Customer(bank.get(0).getBankName(), "봉미선", "1003", 32000)); // 우리은행
		bank.get(1).addCustomer(new Customer(bank.get(1).getBankName(), "짱구", "2001", 25000)); // 신한은행
		bank.get(1).addCustomer(new Customer(bank.get(1).getBankName(), "짱아", "2002", 20000)); // 신한은행
	}

	public void myBank(Scanner sc) {
		// 내 계좌설정
		System.out.println("---내 계좌 설정---");
		this.myBank = searchBank(sc);
		if(this.myBank == null) {
			throw new RuntimeException();
		}
		myBank.showAccountInfo();
	}

	private Customer searchBank(Scanner sc) {
		// 내 계좌 리턴
		System.out.println("은행 > ");
		System.out.println("1.우리은행\n2.신한은행");
		String num = sc.next();
		if(!num.equals("1") && !num.equals("2")) {
			System.out.println("은행선택오류!!");
			return null;
		}
		
		String bank = num.equals("1") ? "우리은행" : "신한은행";
		
		System.out.println("계좌번호입력 > ");
		String account = sc.next();
		
		Customer customer = null;
		for(Bank b : this.bank) {
			if(b.getBankName().equals(bank)) {
				customer = b.findCustomer(account);
				if(customer == null) {
					System.out.println("해당 계좌가 존재하지 않습니다.");
					break;
				}
			}
		}
		return customer;
	}

	// 입금
	public void deposit(Scanner sc) {
		System.out.println("입금금액 > ");
		int amount = sc.nextInt();
		myBank.deposit(amount);
		
	}

	// 출금
	public void withdraw(Scanner sc) {
		System.out.println("출금금액 > ");
		int amount = sc.nextInt();
		myBank.withdraw(amount);
	}

	// 송금
	public void transfer(Scanner sc) {
		System.out.println("송금할 은행 / 계좌번호 입력 > ");
		Customer toCustomer =searchBank(sc);
		
		if(toCustomer == null) {
			System.out.println("상대 계좌가 존재하지 않습니다.");
			return;
		}
		System.out.println("송금금액 > ");
		int amount = sc.nextInt();
		myBank.transfer(toCustomer, amount);
	}

	// 출력
	public void accountPrint(Scanner sc) {
		// 내 계좌확인
		myBank.showAccountInfo();
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
