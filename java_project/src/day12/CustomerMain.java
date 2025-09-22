package day12;

public class CustomerMain {
	

	private static final VIPCustomer[] Customer = null;
	private static boolean customerGrade;

	public static void main(String[] args) {
		// 백화점 고객
		/* - 일반고객 / Gold고객(할인) / VIP고객(할인)
		 * 
		 * 고객 => Customer
		 * - 멤버변수 : 
		 * 고객ID : int customerID
		 * 고객이름 : String customerName
		 * 고객등급 : String customerGrade
		 * 보너스포인트 : int bonusPoint
		 * 적립비율 : double bonusRatio
		 * 등급별 적립 비율
		 * 
		 * - 기본 customerGrade = Silver
		 * - bonusRatio = 0.01 => 구매금액의 1% 적립
		 * 
		 * - 메서드
		 * 1. 보너스 적립 계산 메서드 (calcprice) 매개변수로 지정해서 리턴받기
		 * - 구매금액의 적립 보너스를 계산 => 구매시 bonusPoint 적립 누적
		 * - 보너스 적립, 할인여부도 체크해서 구매 금액을 리턴
		 * 
		 * 2. 출력메서드
		 * - 홍길동 님은 VIP고객이며, 현재 보너스 포인트는 1000점입니다.
		 * - 전담 상담사는 짱구이고, 번호는 1111입니다. <- VIP만
		 * 등급
		 * Silver(기본) / Gold / VIP
		 * - Silver 등급
		 * - 제품을 구입할 때 0% 할인 / 보너스 포인트는 1% 적립
		 * 
		 * - Gold 등급
		 * - 제품을 구입할 때 10% 할인 / 보너스 포인트는 2% 적립
		 * 
		 * - VIP 등급
		 * - 제품을 구입할 때 10% 할인 / 보너스 포인트는 3% 적립
		 * - 전담 상담사를 멤버변수에 추가(agentName, agentNum)
		 * 
		 * Customer => Silver
		 * GoldCustomer => extends Customer{
		 * 		기본 메서드 오버라이딩 해서 사용
		 * }
		 * VIPCustomer extends Customer{
		 * 		추가 + 기본메서드 오버라이딩 해서 사용
		 * }
		 * */
		// 고객 10명을 추가
		Customer[] customerList = new Customer[10];
		customerList[0] = new Customer(1111, "김민수");
		customerList[1] = new GoldCustomer(2222, "김철수");
		customerList[2] = new VIPCustomer(3333, "미카사","에렌","1234");
		customerList[3] = new Customer(4444, "강감찬");
		customerList[4] = new Customer(5555, "이순신");
		customerList[5] = new Customer(6666, "신짱구");
		customerList[6] = new GoldCustomer(7777, "신형만");
		customerList[7] = new Customer(8888, "최순이");
		customerList[8] = new VIPCustomer(9999, "신짱아","봉미선","5678");
		customerList[9] = new Customer(1000, "이훈이");
		
		System.out.println("---할인율과 포인트 계산 출력---");
		int price = 100000;
		for(int i = 0; i < customerList.length; i++) {
			int total = (int) customerList[i].calcprice(price);
			System.out.println(customerList[i].getCustomerName()+ 
					"고객님의 구매금액은 " + total + " / 보너스포인트 "+ customerList[i].getBonusPoint());
		}
		
		System.out.println();
		 price = 200000;
		for(int i = 0; i < customerList.length; i++) {
			int total = (int) customerList[i].calcprice(price);
			System.out.println(customerList[i].getCustomerName()+ 
					"고객님의 구매금액은 " + total + " / 보너스포인트 "+ customerList[i].getBonusPoint());
		}
		
		System.out.println();
		System.out.println("---고객 정보 리스트---");
		
		for(int i = 0; i < customerList.length; i++) {
			customerList[i].printInfo();
		}
		
		// 다운케스팅 사용 예시
		// agentNum = 1001 (둘리) 퇴사 => 1003 (철이)
		for(int i = 0; i < customerList.length; i++) {
			Customer c = customerList[i];
			if(c instanceof VIPCustomer) {
				// VIPCustomer 객체가 맞다면
				VIPCustomer vip = (VIPCustomer)c;
				if(vip.getAgentName().equals("에렌")) {
					vip.setAgentName("장");
					vip.setAgentNum("9999");
				}
			}
		}
		System.out.println();
		System.out.println("---VIP 고객 정보 리스트---");
		for(int i = 0; i < customerList.length; i++) { // 위,아래 둘 다 상관없음
			if(customerList[i] instanceof VIPCustomer) {
				customerList[i].printInfo();				
			}
		}
//		for(int i = 0; i < customerList.length; i++) { 
//			if(customerList[i].getCustomerGrade().equals("VIP")) {
//				customerList[i].printInfo();				
//			}
//		}
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	}

}
