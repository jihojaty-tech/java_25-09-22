package day12;

public class GoldCustomer extends Customer {

	public GoldCustomer(int cusID, String cusName) {
		super(cusID, cusName);
		super.setCustomerGrade("Gold");
		super.setBonusRatio(0.02);
		super.setSaleRatio(0.1);
	}

	public double calcprice(int price) {
		double bonusResult = 0; // 최종 적립 보너스포인트
		double ratioResult = 0; // 할인받은 값
		int total = 0;
		bonusResult = price * super.getBonusRatio();
		super.setBonusPoint((int)(super.getBonusPoint()+bonusResult)); //누적
		ratioResult = price * super.getSaleRatio();
		total = (int)(price - ratioResult);
		return total;	
	}
	public void printInfo() {
		System.out.println(super.getCustomerName() + " 님은 "+ super.getCustomerGrade() + "고객이며, "
				+ "현재 보너스 포인트는 " + super.getBonusPoint() + "점 입니다.");
}
	

}
