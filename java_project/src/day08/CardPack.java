package day08;

public class CardPack {
	/* Card 클래스를 52장 묶은 pack
	 * ♥A~♥K, ♣A~♣K, ◆A~◆K, ♠A~♠K
	 * - 총 카드수 52장의 한묶음 (배열)
	 * - 멤버변수 : 총 52장의 Card 담을 수 있는 배열
	 * 
	 *   메서드()
	 *   - 카드 출력 (Card => print())
	 *   - 카드 섞는 기능
	 *   - 카드를 한 장 빼내는 기능
	 *   - 카드 초기화 기능
	 *   
	 * 생성자
	 * */
//	Card c = new Card();
	
	private Card[] pack = new Card[52];
	private int cnt; // 번지 역할
	
	// 생성자 Cardpack() => 52장의 카드가 생겨서 만들어져야함
	public CardPack() {
		String s = "";
		for(int i = 1; i <= 4; i++) {
			switch(i) {
			case 1 : s = "♥"; break;
			case 2 : s = "♣"; break;
			case 3 : s = "◆"; break;
			case 4 : s = "♠"; break;
			}
			for(int j = 1; j <= 13; j++) {
				Card c = new Card();
				c.setNum(j);
				c.setShape(s);
				pack[cnt] = c;
				cnt++;
			}
		}
		
	}
	// 카드 섞기
	public void cardRandom() {
		for(int i =0; i < pack.length; i++) {            			
			int index = (int)(Math.random()*pack.length);
			Card tmp = pack[i];
			pack[i] = pack[index];
			pack[index] = tmp;
		}
			
	}
	
	// 카드 뽑기
	public Card cardPick() {
		if(cnt == 0) {
			return null;
		}
		cnt--;
		return pack[cnt];
	}
	
	// 카드 뽑은 거 초기화 후 다시 섞기
	public void cardReset() {
		cnt=52;
		cardRandom(); 
	}
	
	
	public void packPrint() {
		System.out.print("CardPack : [");
		for(int i=0; i< pack.length; i++) {
			pack[i].print();
		}
		System.out.println("]");
//		return parkStr ;
	}
	
	public Card[] getPack() {
		return pack;
	}

	public void setPack(Card[] pack) {
		this.pack = pack;
	}

	public int getCnt() {
		return cnt;
	}

	public void setCnt(int cnt) {
		this.cnt = cnt;
	}

	
}
