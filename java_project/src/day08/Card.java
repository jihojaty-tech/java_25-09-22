package day08;

public class Card {
	/* 숫자 : A(1) , 2~10 , J(11) Q(12) K(13)
	 * 모양 : ♥, ♣, ◆, ♠
	 * 위의 범위가 벗어나면 숫자는 1로 모양은 ♥로 정의
	 * ex) ♥A , ♣3 , *13 => ♥K $20 => ♥A
	 * 
	 * - 멤버변수 : 숫자(num) , 모양(shape)
	 * - toString
	 * - 생성자 => 기본생성자만 => ♥A
	 * - print()
	 * */
	
	private int num;
	private String shape;
	private final String RESET = "\u001B[0m";
	private final String RED = "\u001B[31m";
	private final String BLUE = "\u001B[34m";
	private final String BLACK = "\u001B[30m";
	
	public Card() {
		num = 1;
		shape = "♥";
	}
	
	// 출력 메서드
	public void print() {
		 String color = ""; 

		    if (shape.equals("♥")) {
		        color = RED;
		    } else if(shape.equals("◆")) {
		    	color = BLUE;
		    } else {
		    	color = BLACK;
		    }
		    System.out.print(color + shape + RESET);
		    switch (num) {
		        case 1:
		            System.out.print("A ");
		            break;
		        case 11:
		            System.out.print("J ");
		            break;
		        case 12:
		            System.out.print("Q ");
		            break;
		        case 13:
		            System.out.print("K ");
		            break;
		        default:
		            System.out.print(num+ " ");
		    }
		}

	// 기본 출력
	public String toString() {
		return this.num + this.shape;
	}
	
	// 숫자
	public int getNum() {
		return num;
	}

	public void setNum(int num) {
		if(num > 13 || num < 1) {
			this.num = 1;
		} else {
			this.num = num;
		}
	}
	
	//문양
	public String getShape() {
		return shape;
	}
	public void setShape(String shape) {
		if(!shape.equals("♥") && !shape.equals("♣") && !shape.equals("◆") && !shape.equals("♠")) {
			shape = "♥";
		}else {
			this.shape = shape;
		}
	}
	
	
	

}
