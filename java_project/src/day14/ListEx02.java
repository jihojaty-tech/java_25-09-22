package day14;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ListEx02 {
	public static void main(String[] args) {
		/* 숫자를 입력받아서 입력받은 숫자로 list 생성
		 * 출력 => 전체 합계 출력
		 * 
		 * ex) 입력 > 45,78,98,68,51,23,56,94,75,65 enter
		 * split "," => String[]
		 * 숫자로 변환하여 => ArrayList<Integer>
		 * 합계 출력
		 * */
		
		Scanner sc = new Scanner(System.in);
		String str = sc.next();
		String[] num = str.split(",");
		List<Integer> list = new ArrayList<Integer>();
		int sum = 0;
		for(String n : num) {
			int num1 = Integer.parseInt(n);
			list.add(num1);
			sum += num1;
		}
		System.out.println(list);
		System.out.println(sum);
	}
}
