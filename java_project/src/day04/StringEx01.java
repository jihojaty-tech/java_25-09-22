package day04;

public class StringEx01 {

	public static void main(String[] args) {
		// 주민등록번호를 참고하여 생년월일과 성별,나이를 출력 
		String regNum = "990101-1234567"; // 1900년대생 성별 구분 1(남) 2(여)
		String regNum1 = "000101-1456789"; // 2000년대생 성별 구분 3(남) 4(여)

		int today = 2025;
	
		String r = regNum.substring(0 ,regNum.indexOf("-")); // regNum의 생년월일 담을 변수
		String r1 = regNum1.substring(0 ,regNum.indexOf("-")); // regNum1생년월일 담을 변수
		
		String year = regNum.substring(0,2);
		String year1 = regNum1.substring(0,2);
		String month = regNum.substring(2,4);
		String month1 = regNum1.substring(2,4);
		String day = regNum.substring(4,6);
		String day1 = regNum1.substring(4,6);
		System.out.println("생년월일은 : "+year + "년 "+month+"월 "+ day +"일" );
		System.out.println("생년월일은 : "+year1 + "년 "+month1+"월 "+ day1 +"일" );
	
		// 7번째배열이 주민번호 뒷자리 첫번째 배열
		String a = regNum.substring(7,8); // regNum의 주민번호 뒷자리 첫번째
		String a1 = regNum1.substring(7,8); // regNum1의 주민번호 뒷자리 첫번째
		
		String c = regNum.substring(0,2); // regNum의 주민번호 앞자리 배열 2개를 빼오는 변수
		String c1 = regNum1.substring(0,2); // regNum1의 주민번호 앞자리 배열 2개를 빼오는 변수
		
		int b = Integer.parseInt(c); // regNum의 태어난년도 담을 변수
		int b1 = Integer.parseInt(c1); // regNum1의 태어난년도 담을 변수
		
		
		if(a.equals("1") || a.equals("2")) { // regNum의 주민번호 뒷자리가 1또는 2면 1900을 더하고 아니면 2000을 더해라
			b = 1900 -1 ; 
			int age = today - b;
			System.out.println("나이 : " + (age));
			
		}else if (a.equals("3") || a.equals("4")) {
			b1 = 2000 -1;
			int age1 = today -b1;
			System.out.println("나이 : "+ (age1));
		}
		
		if(a1.equals("1") || a1.equals("2")) { // regNum1의 주민번호 뒷자리가 1또는 2면 1900을 더하고 아니면 2000을 더해라
			b = 1900 -1; 
			int age = today - b;
			System.out.println("나이 : " + (age));
			
		}else if (a1.equals("3") || a1.equals("4")) {
			b1 = 2000 -1;
			int age1 = today - b1;
			System.out.println("나이 : "+ (age1));
		}
		
		if(a.equals("1") || a.equals("3")) { // regNum의 주민번호 뒷자리가 1 또는 3이면 남자 2 또는 4면 여자
			System.out.println("성별 : 남자");
		}else if (a.equals("2") || a.equals("4")) {
			System.out.println("성별 : 여자");
		} else {
			System.out.println("잘못된 입력입니다 주민번호를 확인 후 다시 입력해주세요.");
		}
		
		if(a1.equals("1") || a1.equals("3")) { // regNum1의 주민번호 뒷자리가 1 또는 3이면 남자 2 또는 4면 여자
			System.out.println("성별 : 남자");
		}else if (a1.equals("2") || a1.equals("4")) {
			System.out.println("성별 : 여자");
		} else {
			System.out.println("잘못된 입력입니다 주민번호를 확인 후 다시 입력해주세요.");
		}
 

		
		
		
			
				
				
				
		
				
				
				
				
				
				
				
				
				
				
				
				
				
				
				
				
				
				
				
				
				
				
				
	}
	

}
