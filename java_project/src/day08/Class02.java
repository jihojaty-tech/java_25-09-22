package day08;

public class Class02 {

	public static void main(String[] args) {
		
		Test t = new Test();
//		t.x = 1;
//		t.y = 2;
		t.setX(10);
		t.setY(20);
		System.out.println("(" + t.getX() +", "+ t.getY() +")");
		//toString()호출
		System.out.println(t.toString());
	}

}

class Test{
	int x;
	private int y;
	
	
	// 출력에 필요한 메서드 일반적으로 toString() 
	public String toString() {
		return "("+x+", "+y+")";
	}
	
	// private의 멤버변수를 사용하기 위해서는 getter / setter 메서드가 필요
	public int getX() {
		return this.x;
	}
	public int getY() {
		return this.y;
	}
	
	
	public void setX(int x) {
		 this.x = x;
	}
	public void setY(int y) {
		this.y = y;
	}
	
	
}

//class Class02 {
//	같은 패키지 안에 클래스이름은 같을 수 없다 단 패키지가 다르면 가능하다
// 클래스이름을 바꾸고 싶을 땐 단축키 f2 를 눌러서 파일명을 변경할 수 있다
// alt shift R 키를 눌러서 해당 클래스를 사용하고 있는 것들에 이름도 싹 다 같이 바꿔줘야 제대로 사용가능
//}