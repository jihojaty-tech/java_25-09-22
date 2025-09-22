package day01;

public class Variable {

	public static void main(String[] args) {
		// 변수(Variable)
		/* 데이터 타입 변수명; 선언 후 사용
		 * 선언 + 초기값 가능
		 * ex) int num = 0;
		 * 중복선언 불가능
		 * 같은 타입일 경우 동시 선언 가능
		 * 초기값은 각자 지정
		 * 
		 * 기본 데이터 타입은 초기화(초기값을 지정) 해야 사용 가능
		 * =(대입연산자) => 오른쪽에 있는 값을 왼쪽의 변수에 저장(덮어쓰기)
		 * 왼쪽의 값은 반드시 변수여야만 함
		 * 
		 * */
		int num;
		// int num = 0; //중복선언 안됨
		int num1 , num2 = 0, num3 = 0; // 이 같은 경우는 num1은 초기값이 지정되지 않음
		num = 0; // =은 대입연산자
		num1 = num;
		
		// char : ASCII 코드(유니코드) 표에 따른 한 글자만 저장 가능 ' '로 표현
		// String : 문자열 표현 클래스
		char ch = '가';
		System.out.println(ch);
		System.out.println((int)ch); // char를 int로 형변환하면 ASCII코드(유니코드)로 출력 됨
		
		// double
		double dou = 3.1;
		System.out.println(dou);
		
		//byte
		byte b = 1;
		System.out.println(b);
		
		//boolean
		boolean boo = true; // true / false 만 저장가능
		System.out.println(boo);
		
		//float / long은 접미사를 붙여야함
		//float (f , F) / long(l , L)long은 일반적으로 대문자를 붙힘 소문자 l은 1이랑 비슷함
		float f = 1.2f;
		System.out.println(f);
		
		long l = 1L;
		System.out.println(l);
		
		num1 = 020; // 8진법으로 인식 (0~7 10=>8 10이 넘어가고 나서부터는 8진법으로 인식)
		System.out.println(num1);
		
		num2 = 0x10; // 16진법으로 인식 (0~9 10부터는 ABCDEF)
		System.err.println(num2);
		
		// 지역변수의 범위(scope)는 { }(중괄호) 안이다
		//
		{
			int a = 100;
			System.out.println(a);
		}
		    int a = 200;
		    System.out.println(a);
		

	}

}
