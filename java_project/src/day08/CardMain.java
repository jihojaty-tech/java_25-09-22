package day08;

public class CardMain {

	public static void main(String[] args) {
		
		Card c = new Card();
		
//		int num1 = (int)(Math.random()*13)+1;
//		String str[] = {"♥", "♣", "◆", "♠"};
//		int str1 = (int)(Math.random()*4);
//		
//		System.out.println(c);
//		c.setNum(num1);
//		c.setShape(str[str1]);
//		c.print();
//	
//		System.out.println("------------");
//		// shape = 4개
//		// 숫자 = 13개
//		
		CardPack cp = new CardPack();
		System.out.println("-----CardPack------");
		//카드 test 
		System.out.println("딜러가 카드를 섞습니다.");
		cp.cardRandom();
		for(int i = 0; i< cp.getPack().length;i++) {
			cp.getPack()[i].print();
		}
		
		//player 4명
		System.out.println();
		System.out.println("딜러가 카드를 나누고 있습니다");
		Card player1 = cp.cardPick();
		Card player2 = cp.cardPick();
		Card player3 = cp.cardPick();
		Card player4 = cp.cardPick();
		
		System.out.println();
		System.out.println("각 플레이어 카드 오픈");
		System.out.print("player1 > ");
		player1.print();
		System.out.println();
		System.out.print("player2 > ");
		player2.print();
		System.out.println();
		System.out.print("player3 > ");
		player3.print();
		System.out.println();
		System.out.print("player4 > ");
		player4.print();
		
		
	
		System.out.println();
		System.out.println("----------------");
		
//		cp.cardRandom();
//		cp.packPrint();
//		System.out.println(cp);
		
//		cp.cardPick().print();
//		cp.cardPick().print();
//		cp.cardPick().print();
//		cp.cardPick().print();
//		cp.cardPick().print();
		
		
		
		
		
		

	}

}
