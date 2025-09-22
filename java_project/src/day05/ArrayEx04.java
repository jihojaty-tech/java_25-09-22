package day05;

import java.util.Arrays;
import java.util.Collections;

public class ArrayEx04 {

	public static void main(String[] args) {
		// 정수 배열 [10] => 1~ 100 까지의 랜덤수를 저장해서 출력
		// 오름차순 정렬 후 출력
		
		int arr[] = new int[10];
//		Integer[] arr = new Integer[10];
		
		for(int i = 0; i < arr.length; i++) {
			arr[i] = (int)(Math.random()*100)+1;
		}
		System.out.println(Arrays.toString(arr));
		for(int i = 0; i < arr.length-1; i++) {
			for(int j = i+1; j < arr.length; j++) {
			    if(arr[i] > arr[j]) {
			    	int tmp = arr[i];
			    	arr[i] = arr[j];
			    	arr[j] = tmp;
			    }
			}
		}
//		Arrays.sort(arr); // 오름차순 
		//내림차순 정렬방법 => 기본자료형의 배열로는 불가능 =>object
//		Arrays.sort(arr, Collections.reverseOrder()); // 반드시 object여야 되서 Integer로 선언 해야함 내림차순
		System.out.println(Arrays.toString(arr));
		

	}

}
