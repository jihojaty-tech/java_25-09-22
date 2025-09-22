package day13;

import java.util.Scanner;

public class Exception06 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc = new Scanner(System.in);
		int s = sc.nextInt();
		
		Exception06 ex06 = new Exception06();
		// 익셉션을 만드는 이유는 익셉션이 발생하더라도 그 후 구문이 정상 작동하도록 하기 위해서
		try {
			for(int a : ex06.sz(s, 10, 10)) {
				System.out.print(a);
				System.out.print(" ");
			}
			
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		System.out.println("종료");
		
	}
	
	/* size를 입력받아 size의 길이를 가지는 배열을 생성
	 * 랜덤값을 채워 배열을 리턴하는 메서드
	 * 랜덤값의 범위는 start(시작), count(갯수)
	 * - size가 0보다 작으면 예외발생
	 * - count가 0보다 작으면 예외발생
	 * 리턴타입 : 배열 => int[] 
	 * 매개 변수 : int size , int start , int count
	 * */
	
	public int[] sz(int size, int start, int count) throws RuntimeException {
		if(size < 0 || count < 0) {
			throw new RuntimeException("0보다 작을 수 없음");
		}
		
		int size1[] = new int[size];
		for(int i = 0; i < size1.length; i++) {
			size1[i] = (int)(Math.random()*count)+start;
		}
		return size1;
		
	}
	
	
	
	
	
	
}
