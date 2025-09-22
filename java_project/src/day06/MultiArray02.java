package day06;

public class MultiArray02 {

	public static void main(String[] args) {
		/* 2차원 배열
		 * 1 2 3
		 * 4 5 6
		 * 7 8 9 
		 * 10 11 12
		 * 13 14 15
		 * */
		
		int[][] arr = new int[5][3];
		int count = 0;
		for(int i = 0; i < arr.length; i++) {
			for(int j =0; j < arr[i].length; j++) { //arr[0]의 length가 1,2,3 이기때문에 arr[i].length까지가 구문 상 맞음
				count++;
				arr[i][j] = count; //처음 count++을 먼저 선언하고 count를 집어넣으면 count가 1시작이기에 count+1안해도됨
				//arr[i][j] = (int)(Math.random()*90)+10; // 응용
				System.out.print(arr[i][j]+ " ");
				
			}
			System.out.println(); // arr[i]를 증가 시킬때 마다 한 줄 띄움
		}

		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	}

}
