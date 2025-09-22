package day14;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Map02 {

	public static void main(String[] args) {
		// 과목과 점수를 입력받아 map에 저장
		// 종료 키워드가 나올 때 까지 반복 (1=계속 / 0=종료)
		// 출력 / 합계 / 평균
		Scanner sc = new Scanner(System.in);
		Map<String, Integer> map = new HashMap<>();
		String str = "";
		int num = 1;
		int start = 0;
		int sum = 0;
		double avg = 0;
		while(true) {
			try {
				System.out.println("과목을 입력해주세요.");
				System.out.print("과목 입력 : ");
				str = sc.next();
				System.out.println("점수를 입력해주세요.");
				System.out.print("점수 입력 : ");
				num = sc.nextInt();
				map.put(str, num);
				System.out.println("계속하시겠습니까?(1:계속|0:종료)");
				start = sc.nextInt();
			} catch (Exception e) {
				System.err.println("입력값이 잘못 되었습니다.");
				sc.nextLine(); // 버퍼남아있는 값 비우는 역할
			}
			if(start == 0) {
				for(String s : map.keySet()) {
					// s 는 하나의 key
					int value = map.get(s);
					sum += value;
					System.out.println(s + " : " + map.get(s));					
				}
				avg = sum / map.size();
				System.out.print("합계 : " + sum + "점");
				System.out.println(" 평균 : " + avg + "점");
				break;
			}
			
		}
	}

}
