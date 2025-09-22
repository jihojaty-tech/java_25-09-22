package day12;

public class VIPCustomer extends Customer {
	private String agentName; // VIP 상담사 이름
	private String agentNum; // VIP 상담사 번호


	public VIPCustomer(int cusID, String cusName,String agentName, String agentNum) {
		super(cusID, cusName);
		super.setCustomerGrade("VIP");
		super.setBonusRatio(0.03);
		super.setSaleRatio(0.1);
		this.agentName = agentName;
		this.agentNum = agentNum;
	}
	

	public double calcprice(int price) {
		double bonusResult = 0; // 최종 적립 보너스포인트
		double ratioResult = 0; // 할인받은 값
		int total = 0;
		// 부모의 메서드 중 자식이 수정해야 될 내용이 있는 메서드만 오버라이드
		// 구매금액의 본인의 비율만큼 곱해서 보너스 포인트를 누적하고, 구매금액을 리턴
		bonusResult = price * super.getBonusRatio();
		super.setBonusPoint((int)(super.getBonusPoint()+bonusResult));
		ratioResult = price * super.getSaleRatio();
		total = (int)(price - ratioResult);
		return total;	
	}
	
	public void printInfo() {
		System.out.println(super.getCustomerName() + " 님은 "+ super.getCustomerGrade() + "고객이며, "
				+ "현재 보너스 포인트는 " + super.getBonusPoint() + "점 입니다.");
		System.out.println("전담 상담사는 "+ this.getAgentName()+"이고, 호출번호는 "+ 
				this.getAgentNum()+ "입니다.");
}
	

	public String getAgentName() {
		return agentName;
	}
	
	public void setAgentName(String agentName) {
		this.agentName = agentName;
	}
	
	public String getAgentNum() {
		return agentNum;
	}
	
	public void setAgentNum(String agentNum) {
		this.agentNum = agentNum;
	}
}
