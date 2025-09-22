package day01;

public class Exam01 {

	public static void main(String[] args) {
		// 네이버 카페에 제출
		/* 국어, 영어 ,수학 변수로 선언 
		 * 합계와 평균을 출력
		 * 출력 예시)
		 * 국어:89, 영어:79, 수학:69
		 * 합계:XXX , 평균:XXX , 결과:XX
		 * 조건선택 연산자를 이용하여 평균이 80점 이상이면 합격, 아니면 불합격
		 * */
		/*
		int kor = 90 , eng = 79 , math =100; //점수 변수 선언
		int total = kor + eng + math; //합계 구하는 변수 선언
		double avg = total / 3.0; //평균 구하는 변수 선언
		System.out.println("국어 : "+ kor + "  영어 : "+ eng + "  수학 : "+  math); // 각 점수 출력
		boolean result = avg >= 80; // 결과가 참인지 거짓인지 boolean으로 변수선언
		System.out.print("합계 : "+ total + "  평균 : "+ avg); //합계와 평균 출력
		System.out.println("  결과 : "+ ((result)? "합격" : "불합격")); //결과 조건선택 연산자 이용해서 출력
		*/
		
		int kor = 78 , eng = 98 , math = 80;
		int sum = kor + eng + math;
		
		double avg = (double)sum / 3;
		System.out.println("국어 : " + kor + "영어 : " + eng + "수학 : "+ math);
		System.out.print("합계 : " + sum + "  평균 : " + avg);
		System.out.println(" 결과 : " + (avg >= 80? "합격" : "불합격"));
		
		
	
	}

}
