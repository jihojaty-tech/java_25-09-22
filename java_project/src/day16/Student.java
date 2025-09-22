package day16;

public class Student implements Comparable<Student>{
	private String name;
	private int score;
	// Class 생성 student 멤버변수 : 이름,점수
	// student class List 생성후 객체를 추가
	public Student(String name,int score) {
		this.name = name;
		this.score = score;
	}
	
		
	
	@Override
	public String toString() {
		return name + " : " + score;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getScore() {
		return score;
	}
	public void setScore(int score) {
		this.score = score;
	}



	@Override
	public int compareTo(Student o) {
		// this : o 비교
		return this.score - o.getScore(); // 오름차순
	}
			
			
			
}
