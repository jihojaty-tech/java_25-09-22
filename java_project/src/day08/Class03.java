package day08;

public class Class03 {

	public static void main(String[] args) {
		
		Car c = new Car();
		c.setName("BMW");
		c.setColor("black");
		c.setYear(2025);
		System.out.println(c.toString());
		c.power();
		c.print();
		c.speedUp();
		c.speedUp();
		c.speedUp();
		c.speedUp();
		c.speedUp();
		c.speedUp();
		c.speedDown();
		c.speedDown();
		c.speedDown();
		c.speedDown();
		c.speedDown();
		c.speedDown();
		c.speedDown();
		c.power();
		c.print();
		c.speedUp();
		c.speedDown();
		c.power();
		c.print();
		c.speedUp();
		c.speedUp();
		c.power();
		c.print();
		
		Car c2 = new Car();
		System.out.println(c2);
		c2.setName("모닝");
		c2.setColor("흰색");
		c2.setYear(2025);
		System.out.println(c2);
		c2.power();
		c2.print();
		for(int i = 0; i < 6; i ++) {
			c2.speedUp();			
		}
		c2.power();
		c2.print();
		for(int i = 0; i < 6; i ++) {
			c2.speedDown();			
		}
		
		Car c3 = new Car("소나타", "흰색", 2020);
		// toString 호출은 .toString() 안 써도 호출가능
		System.out.println(c3);
		

	}

}

class Car{
	// 멤버변수 : name, color, year, power, speed => private
	private String name;
	private String color;
	private int year;
	private boolean power; //boolean의 기본은 false
	private int speed;
	
	// 생성자 위치 -> 멤버변수 아래 (메서드 위)
	/* 객체를 생성할 때 초기값을 지정해 주는 역할
	 * 기본 생성자 : 컴파일러가 컴파일 시 자동으로 제공(생성자가 존재하면 주지않음)
	 * - object = null / 정수,실수 = 0 / boolean = false
	 * 생성자는 여러개 생성 가능(생성자 오버로딩)
	 * 생성자 오버로딩 조건 : 매개변수의 개수가 다르거나, 타입이 달라야 함
	 * 생성자를 사용자가 생성하면 기본 생성자는 사라짐
	 * 생성자를 만들 때 꼭 기본생성자와 같이 생성하면 됨
	 * public 클래스명(매개변수){
	 *    	멤버변수 세팅
	 * }
	 * 생성자는 리턴타입이 없는 메서드와 같은 형태
	 * */
	// 기본생성자
	public Car() { }
	
	//매개변수가 있는 생성자
	public Car(String name, String color, int year) {
		this.name = name;
		this.color = color;
		this.year = year;
	}
	
	// 메서드 =>
	// 시동 켜기 / 시동 끄기 메서드 만들기
	// 꺼짐 = > 켜짐 / 켜짐 => 꺼짐 / 현 상태 : false
	public void power() { // power를 호출하면 시동이 켜짐 => power를 다시 호출하면 시동이 꺼짐
		if(speed > 0) {
			System.out.println("시동을 끌 수 없습니다");
		}else {
		power = !power;
		}
	}
	
	
	// power,speed 상태 print()
	public void print() {
		System.out.println((power? "ON" : "OFF") + " / " + speed);
		
	}
	
	public void powerFalseTrue() { //시동이 꺼져있을때 speed up/down을 한다면 출력할 메서드 생성
		System.out.println("시동이 꺼져있습니다. /\n 시동을 먼저 켜주세요");
	}
	//speedUp(악셀 밟기)
	public void speedUp() {
		if(power) { //시동이 걸려져 있어야만 실행가능
		if(speed >= 100) { //speed가 100 초과로 올라갈수 없음
			speed = 100;
		} else {
		speed += 20;
		}
		print();
		}else {
			powerFalseTrue();
		}
	}
	
	//speedDown(브레이크 밟기)
	public void speedDown() {
		if(power) {//시동이 걸려져 있어야만 실행가능
		if(speed <= 0) { //speed가 0 미만으로 내려갈수 없음
			speed = 0;
		} else {
			speed -= 20;
		}
		print();
		}else {
			powerFalseTrue();
		}
	}
	
	
	// toString
	public String toString() {
		return  "차종 : "+ name + 
				",\n" + "색상 : " +color + 
				",\n" + "연식 : "+ year; // +
//				",\n" + "시동on : " + power +  // 시동과 속도는 시동이 켜졌을때 표현하고 싶으면 나중에 출력
//				",\n" + "속도 : " + speed;
	}
	
	
	// getter / setter
	// name
	public String getName() {
		return this.name;
	}
	public void setName(String name) {
		this.name = name;
	}
	//color
	public String getColor() {
		return this.color;
	}
	public void setColor(String color) {
		this.color = color;
	}
	//year
	public int getYear() {
		return this.year;
	}
	public void setYear(int year) {
		this.year = year;
	}
	//power // boolean만은 get / set이 아니라 is /set이다
	public boolean getPower() {
		return this.power;
	}
	public void setPower(boolean power) {
		this.power = power;
	}
	//speed
	public int getSpeed() {
		return this.year;
	}
	public void setSpeed(int speed) {
		this.speed = speed;
	}
}