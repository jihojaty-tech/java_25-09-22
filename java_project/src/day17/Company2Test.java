package day17;

public class Company2Test {
	public static void main(String[] args) {
		System.out.println(Company2.APPLE.getValue());
		
		
		for(Company2 c : Company2.values()) {
			System.out.println(c.getValue());
		}
		
		System.out.println(Company2.APPLE.ordinal()); // 해당 값이 몇번째 있는지 확인 0번지 부터 순번
		
	}

}
