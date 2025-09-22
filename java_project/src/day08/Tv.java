package day08;

public class Tv {
	// 멤버변수 : brand, power, ch, vol, 
	private String brand;
	private boolean power;
	private int ch;
	private int vol;
//	private int[] vip = new int[5];
//	private int count;
	// 선호채널 배열
	private int[] faver = new int[5];
	private int count;
	
	// 기본생성자
	public Tv() {
		ch = 1;
		vol = 3;
	}
	
	// brand만 받는 생성자
	public Tv(String brand) {
		this(); // 생성자 호출
		this.brand = brand;
	}
	
	// pick()이란 메서드를 만들고 실행 시 선호채널로 등록
	public void pick() {
		if(faver.length == count) { //이렇게 하게 되면 선호채널이 5개 넘어가면 초기화 하는데 이건 생각해보고 수정
			count = 0;
		}
		// count는 faver의 번지 역할을 하는 변수
		faver[count] = ch;
		count++;
		System.out.println(ch + "번 을 선호채널로 등록합니다.");
	}
	
	// faverPrint()를 실행하면 선호채널 출력
	public void faverPrint() {
		System.out.println("--선호채널 목록--");
		System.out.print("[");
		for(int i = 0; i < faver.length; i++) {
			if(i == faver.length -1) {
				System.out.print(faver[i]);				
			} else {
				System.out.print(faver[i]+",");
			}
		}
		System.out.print("]");
		
	}
	//메서드
	public void power() {
		power = !power;
	}
	
	// 전원,채널 표시
	public void print() {
		System.out.println("전원 : " + (power? "ON" : "OFF") + " 채널 : " + ch );
		
	}
	
	// 소리 표시
	public void printVol() {
		System.out.println("소리 : " + vol);
	}
	
	// 전원켜달라 표시
	public void powerTrueFalse() {
		if(!power) {
			System.out.println("전원을 켜주세요");
		}
	}
	
//	// ch 선호채널 만들기
//	public void chVip() {
//		System.out.println("현재 채널을 선호채널로 저장합니다.");
//		vip[count] = ch;
//		count++;
//	}
//	// ch 선호채널 출력
//	
//	public void vipPrint() {
//		System.out.println("--선호채널 확인--");
//		System.out.print("(");
//		for(int i = 0; i < vip.length; i++) {
//			if(i == vip.length-1) {
//				System.out.print(vip[i]);
//			} else {
//				System.out.print(vip[i] + ", ");
//			}
//		}
//		System.out.print(")");
//	}
//	
//	//ch 선호채널 접속
//	public void vipIn() {
//		//해야함
//	}
	// ch 
	public void chUp() {
		if(power) {
		if(ch > 20) { // 20번 넘어가면 채널을 0으로 초기화
			ch = 0;
		} else {
			ch++;
			print();
		}
		}
		powerTrueFalse();
		
	}
	public void chDown() {
		if(power) {
		if(ch < 0) { // 0번아래로 가면 채널을 20으로 초기화
			ch = 20;
		} else {
			ch--; 
			print();			
		}
		}
		powerTrueFalse();
		
	}
	
	// vol 
	public void volUp() {
		if(power) {
		if(vol >= 10) {
			vol = 10;
			System.out.println("최대 볼륨");
		}else {
			vol++;
			printVol();
		}
		}
		powerTrueFalse();
		
	}
	public void volDown() {
		if(power) {
		if(vol <= 0) {
			vol = 0;
			System.out.println("음소거");
		} else {
			vol--;
			printVol();
		}
		}
		powerTrueFalse();
	}
	/* power()
	 * chUp() / chDown() 20번까지 20번 넘어가면 0으로 순환
	 * 1씩 증가 / 감소 
	 * 
	 * volUp() / volDown() 0~10까지 1씩 증가/감소
	 * 0~10 10이 넘으면 10~ , 0보다 작으면 음소거라고 출력
	 * 
	 * */
	
	// 출력도우미
	public String toString() {
		return "[ TV brand : " + brand+ " ]";		
	}
	
	// brand 
	public String getBrand() {
		return brand;
	}
	public void setBrand(String brand) {
		this.brand = brand;
	}
	// power 
	public boolean isPower() {
		return power;
	}
	public void setPower(boolean power) {
		this.power = power;
	}
	// ch 
	public int getCh() {
		return ch;
	}
	public void setCh(int ch) {
		this.ch = ch;
	}
	// vol
	public int getVol() {
		return vol;
	}
	public void setVol(int vol) {
		this.vol = vol;
	}
	
	

}
