package day09;

import java.text.DecimalFormat;

public class Report {
	
	// 멤버 변수 이름		국어		영어		수학		합계		평균		등수
	private String name;
	private int kor;
	private int eng;
	private int math;
	private int sum;
	private double avg;
	private int rank;
	
	// 기본생성자()
	public Report() {
	}
	
	// 생성자 (이름,국어,영어,수학)
	public Report(String name,int kor,int eng,int math) {
		this();
		this.name = name;
		this.kor = kor;
		this.eng = eng;
		this.math = math;
		sum = kor + eng + math;
		avg = (double)sum / 3;
		
	}
	
	// 합계,평균 계산 메서드
	public void finishSum() {
		sum = kor + eng + math;
		
	}
	public void finishAvg() {
		avg = (double)sum / 3;
	}
	
	// 출력 메서드
	public void print() {
		DecimalFormat df = new DecimalFormat("##.00"); // 소수점 2자리까지만 나오게 해주는 객체생성
		System.out.print(name + "\t" + kor + "\t" + eng + "\t" + math + "\t" +
				sum + "\t" + df.format(avg) + "\t" + rank);
		System.out.println();
	}
	
	
	
	
	// getter / setter
	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getKor() {
		return kor;
	}

	public void setKor(int kor) {
		this.kor = kor;
	}

	public int getEng() {
		return eng;
	}

	public void setEng(int eng) {
		this.eng = eng;
	}

	public int getMath() {
		return math;
	}

	public void setMath(int math) {
		this.math = math;
	}

	public int getSum() {
		return sum;
	}

	public void setSum(int sum) {
		this.sum = sum;
	}

	public double getAvg() {
		return avg;
	}

	public void setAvg(int avg) {
		this.avg = avg;
	}

	public int getRank() {
		return rank;
	}

	public void setRank(int rank) {
		this.rank = rank;
	}
}
