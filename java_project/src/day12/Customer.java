package day12;

public class Customer {
	// 멤버변수
	private int customerID; // 고객 ID
	private String customerName; // 고객 이름
	private String customerGrade; // 고객 등급
	private int bonusPoint; // 보너스 포인트
	private double bonusRatio; // 적립비율
	private double saleRatio; // 할인 비율
	
	// 생성자
	public Customer(int cusID, String cusName) {
		this.customerID = cusID;
		this.customerName = cusName;
		this.customerGrade = "Silver";
		this.bonusRatio = 0.01;
		this.saleRatio = 0;
	}
	
//	- 메서드
//	 * 1. 보너스 적립 계산 메서드 (calcprice) 매개변수를 지정해서 리턴받기
//	 * - 구매금액의 적립 보너스를 계산 => 구매시 bonusPoint 적립 누적
//	 * - 보너스 적립, 할인여부도 체크해서 구매 금액을 리턴
	public double calcprice(int price) {
		double bonusResult = 0; // 최종 적립 보너스포인트
		double ratioResult = 0; // 할인받은 값
		int total = 0;
		bonusResult = price * bonusRatio;
		bonusPoint += (int)bonusResult;
		ratioResult = price * saleRatio;
		total = (int)(price - ratioResult);
		return total;
		
	}
	
//	2. 출력메서드
//	 * - 홍길동 님은 VIP고객이며, 현재 보너스 포인트는 1000점입니다.
//	 * - 전담 상담사는 짱구이고, 번호는 1111입니다. <- VIP만
	public void printInfo() {
			System.out.println(customerName + " 님은 "+ customerGrade + "고객이며, "
					+ "현재 보너스 포인트는 " + bonusPoint + "점 입니다.");
	}
	// toString
	public String toString() {
		return "Customer [customerID=" + customerID + ", customerName=" + customerName + ", customerGrade="
				+ customerGrade + ", bonusPoint=" + bonusPoint + ", bonusRatio=" + bonusRatio + ", gradebonus="
				+ saleRatio + "]";
	}
	
	// get/set
	public int getCustomerID() {
		return customerID;
	}
	public void setCustomerID(int customerID) {
		this.customerID = customerID;
	}
	public String getCustomerName() {
		return customerName;
	}
	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}
	public String getCustomerGrade() {
		return customerGrade;
	}
	public void setCustomerGrade(String customerGrade) {
		this.customerGrade = customerGrade;
	}
	public int getBonusPoint() {
		return bonusPoint;
	}
	public void setBonusPoint(int bonusPoint) {
		this.bonusPoint = bonusPoint;
	}
	public double getBonusRatio() {
		return bonusRatio;
	}
	public void setBonusRatio(double bonusRatio) {
		this.bonusRatio = bonusRatio;
	}
	public double getSaleRatio() {
		return saleRatio;
	}
	public void setSaleRatio(double saleRatio) {
		this.saleRatio = saleRatio;
	}

}
/* - 일반고객 / Gold고객(할인) / VIP고객(할인)
 * 
 * - 기본 customerGrade = Silver
 * - bonusRatio = 0.01 => 구매금액의 1% 적립
 * 
 * - 메서드
 * 1. 보너스 적립 계산 메서드 (calcprice) 매개변수를 지정해서 리턴받기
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
