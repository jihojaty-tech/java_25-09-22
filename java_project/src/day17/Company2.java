package day17;

public enum Company2 {
	SK("에스케이"), // 값에 정수를 넣고 싶으면 "" 안 해도 됨
	KT("케이티"),
	LG("엘지"),
	SAMSUNG("삼성"),
	APPLE("애플");
	// 값을 저장한 변수 생성
	private final String value;
	
	Company2(String value) { // 생성자 접근제한자는 private만 가능
		this.value = value; 
	}

	public String getValue() {
		return value;
	}
	
}
