package day02;

import java.util.Scanner;

public class If02 {

	public static void main(String[] args) {
		/*국어 , 영어 , 수학 점수를 입력 받아
		 * 합계,평균,pass여부를 출력
		 * pass 기준은 80점이상
		 * 각 과목 중에 하나라도 0이상 100이하가 아닐 경우 합계를 구하면 안됨
		 * return; : 리턴 값을 주고 메서드 종료 (void)는 리턴 값이 없음
		 * 
		 * method return void => 리턴 값이 없음
		 * */
		
		Scanner sc = new Scanner(System.in);
		System.out.print("국어 점수를 입력 :");
		int kor = sc.nextInt();
		System.out.print("영어 점수를 입력 :");
		int eng = sc.nextInt();
		System.out.print("수학 점수를 입력 :");
		int math = sc.nextInt();
		
		int total = kor + eng + math;
		double avg  = (double)total / 3;
		
		// 모든 조건은 하나씩 구분해서 사용
		//조건들 간의 연결은 and(&&) or(||)로 해야함
		
		if((kor > 100 || kor < 0) || (eng > 100 || eng < 0) || (math > 100 || math < 0)){
			System.out.println("잘못된 점수입니다.");
			return;
		}else {
			System.out.println("합계 : "+ total + " 평균 : "+ avg);
		} if(avg >= 80) {
			System.out.println("pass");
		} else {
			System.out.println("fail");
		}
		

	}

}
