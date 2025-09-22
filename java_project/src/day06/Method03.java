package day06;

public class Method03 {
	// 메서드 정의
	// 두 정수의 합을 리턴하는 메서드
	public int sum(int num1, int num2) {
		return num1 + num2;
	}
	// 두 정수의 차를 리턴하는 메서드
	public int sub(int num1, int num2) {
		return num1 - num2;
	}
	// 두 정수의 곱을 리턴하는 메서드
	public int mul(int num1, int num2) {
		return num1 * num2;
	}
	// 두 정수의 /을 리턴하는 메서드 (double)
	public double div(double num1 , double num2) {
		if(num1 == 0 || num2 ==0) {
			return -99999999;
		}
		return (double)num1 / num2;	
	}
	// 두 정수의 %를 리턴하는 메서드
	public int mod(int num1, int num2) {
		if(num1 == 0 || num2 ==0) {
			return -99999999;
		}
		return num1 % num2;
	}

	public static void main(String[] args) {
		
		// + - * / % 기능을 하는 메서드를 생성
		// main에서 호출 => 출력
		
		Method03 m3 = new Method03();
		// 다른 클래스에서 생성한 메서드 호출
		Method02 me2 = new Method02();
		int s = me2.sum(100, 200);
		System.out.println(s);
		
		int num1 = 10, num2 = 0;
		// num1과 num2의 + - * / %의 결과를 메서드를 호출하여 출력
		
		//합
		int sum = m3.sum(num1, num2);
		System.out.println(sum);
		
		//차
		int sub = m3.sub(num1, num2);
		System.out.println(sub);
		
		//곱
		int mul = m3.mul(num1, num2);
		System.out.println(mul);
		
		//나누기
		double div = m3.div(num1, num2);
		if(div == -99999999) {
			System.out.println("0으로 나눌 수 없습니다.");
		}else {
		System.out.println(div);
		}
		//몫
		int mod = m3.mod(num1, num2);
		if(mod == -99999999) {
			System.out.println("0으로 나눌 수 없습니다.");
		}else {
		System.out.println(mod);
		}						
		

	}

}
