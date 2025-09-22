package day09;

import java.util.Scanner;

public class ReportMain {

	public static void main(String[] args) {
		
		// 레포트 배열
		// 데이터 스캐너로 받기
		// 순위 계산
		Scanner sc = new Scanner(System.in);
		System.out.print("테스트 인원을 입력해주새요 = > ");
		int cnt = sc.nextInt();
		Report[] re = new Report[cnt];
		
		for(int i = 0; i < re.length; i++) {
			System.out.print("이름을 입력해주세요 : ");
			sc.nextLine();
			String name = sc.nextLine();
			System.out.println("점수를 입력해주세요");
			System.out.print("국어 : ");
			int kor = sc.nextInt();
			System.out.print("영어 : ");
			int engNum = sc.nextInt();
			System.out.print("수학 : ");
			int mathNum = sc.nextInt();	
			Report r = new Report(name, kor, engNum, mathNum);
			re[i] = r;
		} 
		for(int i = 0; i < cnt; i++) {
			int rank = 1;
			for(int j = 0; j < cnt; j++) {
				if(re[i].getSum() < re[j].getSum()) {
					rank++;
				}
			}
			re[i].setRank(rank);
		}
		
		// 출력
		System.out.println("이름" + "\t" + "국어" + "\t" + "영어" + "\t" + "수학" +
				"\t" + "합계" + "\t" + "평균" + "\t" + "등수");
		for(int i = 0; i < re.length; i++) {
			re[i].print();
		}
		
		

		
	}
}
