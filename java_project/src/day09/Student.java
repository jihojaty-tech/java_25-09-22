package day09;

import java.util.Arrays;

public class Student {
	// 수강 과목은 여러과목을 들을 수 있음[5] / 기간[5]
		// 수강 과목 추가는 메서드가 1번 호출될때마다 1개의 수강과목,기간이 추가
		
		// 수강 과목 취소 : 메서드가 1번 호출될때마다 내가 선택한 수강과목이 삭제
		
		// 기본 Student[5] 더 추가되면 배열복사
		
		// 출력 메서드
		/* ex) 홍길동 010-1111-1111 030101 23 
		 * KOREAIT , 강남
		 * java, 2025-08-01 ~ 2025-08-30
		 * 웹개발국비, 2025-08-26 ~ 2026-02-14
		 * DB 2025-09-15 ~ 2025-10-15
		*/
	
	// 학생정보를 관리하기 위한 클래스 생성
	// 학생 기본 정보 : 이름, 전화번호, 생년월일, 나이
	private String name;
	private String phoneNum;
	private String birth;
	private int age;
	
	// 학원 정보 : 학원명 = "KOREAIT", 지점
	// 주로 회사명 / 브랜드/로고 등은 바뀌지 않기에 변하지 않는 값(상수) final 처리
	// final이 들어오면 변수명은 무조건 다 대문자
	private final String ACNAME = "KOREAIT"; 
	private String acplace;
	
	// 수강 과목 : 수강과목, 기간
	private String[] clName = new String[5]; // 수강 과목
	private String[] term = new String[5]; // 수강 기간
	// 멤버 변수에 배열이 존재한다면 index 변수를 사용하는 것이 편리함
	private int count;
	
	// 기본생성자
	public Student() {
	}
	
	public Student(String name, String phoneNum) {
		this.name = name;
		this.phoneNum = phoneNum;
		
	}
	// 생성자 오버로딩
	public Student (String name , String phoneNum , String acplace) {
		this(name,phoneNum);
		this.acplace = acplace;
	}
	

	public Student ( String name, String birth , String phoneNum , int age, String acplace) {
		// 생성자 호출
		this(name,phoneNum,acplace); // 호출하는 순서가 호출하는 메서드와 순서가 같아야함 
		this.birth = birth;
		this.age = age;
	}

	// 출력메서드
	public void printInfo() {
		// 학생의 기본정보 출력 메서드
		System.out.println("--학생정보--");
		System.out.println("이름 : " + name + " ( " + age + " 세 " + birth + " ) " + phoneNum);
	}
	// 학원정보
	public void printCompany() {
		System.out.println(ACNAME + "(" + acplace + ")");
	}
	
	public void printCourse() {
		// 수강 과목이 없다면 => 수강과목이 없습니다
		if(count == 0) {
			System.out.println("수강 과목이 없습니다.");
			return;
		}
		// count가 있다면 count 까지만 출력 => 등록되지 않은 null값은 출력X
		for(int i = 0; i < count; i++) {
			System.out.println(clName[i]+"[" + term[i] + "]");
		}
	}
	
	// 수강과목 + 기간 추가 메서드
	// main 에서 받은 과목과 기간을 매개변수로 받아 배열에 저장하는 메서드
	// 매개변수 : String clName, String term
	public void insertCourse(String clName, String term) {
		// count의 값(배열)이 다 차면 증가
		// count == 0 
		if(count == clName.length()) {
			// 배열복사
			String clNameTmp[] = new String[clName.length()+5];
			String termTmp[] = new String[term.length()+5];
			
			// arraycopy
			System.arraycopy(this.clName,0,clNameTmp,0,clName.length());
			System.arraycopy(this.term,0,termTmp,0,term.length());
			
			// 기존 배열의 참조변수에 객체를 바꿔치기
			this.clName = clNameTmp;
			this.term = termTmp;
		}
		this.clName[count] = clName;
		this.term[count] = term;
		count++;
	}
	
	// 내부 확인용
	public String toString() {
		return "Student [name=" + name + ", phoneNum=" + phoneNum + ", birth=" + birth + ", age=" + age + ", ACNAME="
				+ ACNAME + ", acplace=" + acplace + ", clName=" + Arrays.toString(clName) + ", term="
				+ Arrays.toString(term) + ", count=" + count + "]";
	}
	
	
	

	
	public String getName() {
		return name;
	}
	
	public void setName(String name) {
		this.name = name;
	}
	
	public String getPhoneNum() {
		return phoneNum;
	}
	
	public void setPhoneNum(String phoneNum) {
		this.phoneNum = phoneNum;
	}
	
	public String getBirth() {
		return birth;
	}
	
	public void setBirth(String birth) {
		this.birth = birth;
	}
	
	public int getAge() {
		return age;
	}
	
	public void setAge(int age) {
		this.age = age;
	}
	
	public String getAcplace() {
		return acplace;
	}
	
	public void setAcplace(String acplace) {
		this.acplace = acplace;
	}
	
	public String[] getClName() {
		return clName;
	}
	
	public void setClName(String[] clName) {
		this.clName = clName;
	}
	
	public String[] getTerm() {
		return term;
	}
	
	public void setTerm(String[] term) {
		this.term = term;
	}
	
	public String getACNAME() {
		return ACNAME;
	}
	
	public int getCount() {
		return count;
	}
	
	
}