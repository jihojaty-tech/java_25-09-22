package day16;

public class InnerClass01 {

	public static void main(String[] args) {
		// InnerClass : 내부 클래스
		/* 클래스 내부에 선언한 클래스
		 * 외부클래스가 쓰려고 직접 선언하는 경우가 많고, 다른 클래스에서
		 * 해당 내부 클래스를 사용할 일이 없고, 외부 클래스만이 사용하려고 할 때
		 * - 중첩 클래스 라고도 함
		 * 
		 * 내부적으로 내용할 경우 클래스를 private 으로 선언하고 사용하는 것을 권장
		 * 내부 클래스는 외부 클래스가 생성 된 후 생성됨
		 * private이 아닌 내부 클래스는 외부에서 접근 가능함.
		 * */
		OutClass outClass = new OutClass();
		System.out.println("내부 클래스의 호출");
		outClass.usingClass();
		
		outClass.getInClass().inTest(); // 이 방법도 사용가능
		
		OutClass.InClass inClass = outClass.new InClass();
		
		inClass.inTest(); // 직접 inTest에 접근

	}

}
// 내부 클래스에 메서드를 메인에서 사용할땐 외부 클래스에서 내부 클래스를 사용하기 위한 메서드를 만들고 그 메서드를 외부 클래스객체에서
// 호출해서 사용하던지 외부 클래스 생성자에서 내부 클래스 객체를 생성해서 사용
class OutClass{
	private int num = 10;
	private static int sNum = 20;
	private InClass inClass;
	
	public OutClass() {
		// 외부 클래스의 생성자로 내부 클래스의 객체 생성
		inClass = new InClass();
	}

	class InClass{
		int inNum = 100;
//		static int sinNum = 200; // 불가능
		
		void inTest() {
			System.out.println("OutClass num = " + num);
			System.out.println("OutClass sNum = " + sNum);
			System.out.println("InClass inNum = " + inNum);
		}
	}
	
	// InClass를 사용하기 위한 메서드
	void usingClass() {
		inClass.inTest();
	}

	public int getNum() {
		return num;
	}

	public void setNum(int num) {
		this.num = num;
	}

	public static int getsNum() {
		return sNum;
	}

	public static void setsNum(int sNum) {
		OutClass.sNum = sNum;
	}

	public InClass getInClass() {
		return inClass;
	}

	public void setInClass(InClass inClass) {
		this.inClass = inClass;
	}
	
}