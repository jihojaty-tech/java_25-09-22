package day01;

public class HelloWorld {

	public static void main(String[] args) {
		// Class package 안에 있어야 함
		// Class 대문자로 시작(공백 안됨)
		// class 이름에 여러 단어를 쓰고 싶다면 카멜표기법으로 사용
		// ex) HelloWorld
		// 대소문자를 구분함 HelloWorld / Helloworld 둘이 다름
		// 주석 : 프로그램으로 읽히지 않는 라인 // <= 한 줄 주석
		/* <= 여러줄 주석
		 * ctrl +/ => 주석 단축키
		 * 
		 * 창이 닫혔을땐 window 들어가서 showview에서 다시 키면 됨
		 * println(); => 줄 바꿈이 있는 출력
		 * print(); => 줄 바꿈이 없는 출력
		 * printf(); => 포맷형 출력(c언어에서 주로 사용)
		 * */
		
		System.out.println("Hello JAVA!!"); // 기본출력
		System.out.print("Hello JAVA World~!!");
		System.out.print("Test01");
		// 줄 바꿈만 하고 싶을땐
		System.out.println(); 
		//print() 는 아무것도 출력하지 않으면 에러가 남
		//printf() => %d(정수) , %s(문자열) , %c(문자) , %f(실수) , \n(줄바꿈) , \t(탭)
		System.out.printf("%s\n" ,"Hello JAVA~!!");
		System.out.printf("%d\n", 10);
		// java에서는 주로 println()을 사용함
		// java "문자열" => 문장 , '가' => 한글자 , 숫자는 그냥 사용
		
		// 변수
		// 데이터 타입 변수명 = 값;
		// ex)
		int num = 10; //선언과 동시에 초기값을 부여
		num = 20; // 값을 재할당
		
		int num1; //선언만 함
		num1 = 10; //초기값을 할당
		
		final String COMPANY = "KOREA IT"; //상수 선언(상수는 변수명을 대문자로 해서 구분하기 쉽게함)
		// final은 더 이상 해당 변수명에 값을 변경 할 수 없음
		
		char a = 'a';
		System.out.println(a);
		
		
		
		
		
		
		
		
		
		
		
		
		
		

	}

}
