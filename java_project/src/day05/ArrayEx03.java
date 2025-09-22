package day05;

import java.util.Arrays;

public class ArrayEx03 {
	public static void main(String[] args) {
		// 정수 배열[10] 생성 후
		// 1~10까지 저장 후 출력
	    // 배열의 번지는 0~9까지
		
		// 값을 출력 for Arrays.toString()
		
		int num[] = new int[5];
		
		for(int i = 0; i < num.length; i++) {
			num[i] = i + 1;
		}
		System.out.println(Arrays.toString(num));
		
		// 교환에 필요한 랜덤 번지 추출 0~9
		
		
		for(int i =0; i <num.length; i++) {
            // 교환에 필요한 번지 추출             			
			int index = (int)(Math.random()*num.length);
			// 교환
			int tmp = num[i];
			num[i] = num[index];
			num[index] = tmp;
			
		}
		System.out.println("----------------");
		System.out.println(Arrays.toString(num));
		
		// [5, 3, 1, 2, 4]
		// 원래대로 정렬
		// 작은 수 부터 정렬 => 오름 차순
		// 큰 수 부터 정렬 => 내림차순
		// [1, 5, 3, 2, 4] => 1pass
		// [1, 2, 5, 3, 4] => 2pass
		// [1, 2, 3, 5, 4] => 3pass
		// [1, 2, 3, 4, 5] => 4pass
		
		
//		if(앞 > 뒤) {
//			교환
//		}
		for(int i = 0; i < num.length-1; i++) {
			for(int j = i+1; j < num.length; j++) {
				if(num[i] > num[j]) { //오름차순 //내림차순은 if문에서 부등호만 바뀌면 내림차순
					int tmp = num[i];
					num[i] = num[j];
					num[j] = tmp;
					
				}
			}
		}
		System.out.println("----------------");
		System.out.println(Arrays.toString(num));
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	}

}
