package day04;

public class String01 {

	public static void main(String[] args) {
		// String class : 문자열을 다루기 위한 클래스 => 데이터타입,기본자료형 (x)
		// class : 여러가지 기능을 담고 있는 정의서
		// 클래스타입 객체명 = new 클래스명(생성자);
		// String str = new String();
		
		String str = "abc c def c"; // 일반 자료형 처럼 사용이 가능
		System.out.println(str);
		
		// length : 전체 글자수 (글자의 총 길이)띄어쓰기 포함

		System.out.println("--length--");
		System.out.println(str.length());
		
		// charAt(index) : index 번지에 있는 문자를 char 로 반환 
		
		System.out.println("--charAt--");
		System.out.println(str.charAt(1));
		
		// substring : 문자열 추출 string 대문자 아님
		System.out.println("--subString--");
		System.out.println(str.substring(4)); // 4번지부터 끝까지
		System.out.println(str.substring(0, 3)); // 시작번지는 포함 마지막번지는 미포함
		
		// equals() : 두 문자가 같은지 비교(대소문자 구분)
		// 같으면 true 다르면 false로 
		// 참조 자료형은 == 라는 연산자로 비교 하면 주소가 같은지 비교		
		System.out.println("--equals--");
		System.out.println(str.equals("abc def")); //str이랑 abc def랑 순서는 바껴도 상관없음
		
		// indexOf() : 문자의 위치(index)를 찾아주는 기능, 공백도 찾아줌
		// 한 문자열에 같은 단어가 여러개면 처음으로 일치하는 값만 리턴
		// 찾는 문자가 없으면 -1을 리턴
		System.out.println("--indexOf--");
		System.out.println(str.indexOf("c", 3)); // 반복문을 통해서 중간 c를 찾을 수 있다 , 찾을 시작 위치 정할 수 있음
		System.out.println(str.lastIndexOf("c")); // 한 문자열에 같은 단어가 여러개면 마지막의 일치하는 값만 리턴
		
		System.out.println("--------------------");
		// email 에서 id만 추출해서 출력
		String email = "abc123!@naver.com";
//	    int index = email.indexOf("@");
		String e = email.substring(0, email.indexOf("@"));
		System.out.println(e);
		
		// email에서 id제외 출력
		String e1 = email.substring(email.indexOf("@")); // 골뱅이 제외하려면 ("@") 뒤에 +1 붙이면 됨
		System.out.println(e1);
		
		// str.compareTo(str2) : str, str2를 비교하여
		// 사전순으로 앞이면 -, 같으면 0 뒤면 + 값으로 리턴
		// 문자 정렬시 사용
		System.out.println("---comparTo---");
		System.out.println("a".compareTo("a"));
		
		// contains : 해당 문자를 포함하고 있는지 체크 true/false 로 나옴
		System.out.println("---contains---");
		String file = "Hellojava.html";
		System.out.println(file.contains("java"));
		
		// concat : 이어 붙이기 +(연결연산자와 같은 의미)
		System.out.println("---concat---");
		System.out.println("abc".concat(file));
		System.out.println("abc" +file); // 같은 의미지만 가끔 +가 안 먹을 때 사용해야함
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	}

}
