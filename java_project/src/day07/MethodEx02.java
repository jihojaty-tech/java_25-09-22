package day07;

import day06.Method03;

public class MethodEx02 {
	
	// 1. 배열을 받아 배열을 출력하는 메서드
	// 매개변수 : 배열 => int[] arr
	// 출력해야 되서 리턴 타입 void
	public void printArr(int[] arr) {
		for(int i : arr) {
			System.out.print(i + " ");
		}
		System.out.println();
	}
	// 2. 배열을 받아 배열을 오름차순으로 정렬하는 메서드
	// 매개변수 : 배열 => int[] arr
	// 리턴타입 : void
	public void sortArray(int[] arr) {
		for(int i = 0; i<arr.length-1; i++){
			for(int j = i + 1 ; j<arr.length; j++) {
				if(arr[i] > arr[j]) { // 오름차순
					//교환
					int tmp = arr[i];
					arr[i] = arr[j];
					arr[j] = tmp;
				}
			}
		}
	}
	// 3. 배열을 받아 배열의 합계와 평균, 최대, 최소를 출력하는 메서드
	// 매개변수 : 배열 => int[] arr
	// 리턴타입 : void
	public void resultPrint(int[] arr) {
		int sum = 0; int max = arr[0]; int min = arr[0];
		for(int i = 0; i < arr.length; i++) {
			sum +=arr[i];
			max = Math.max(max, arr[i]);
			min = Math.min(min, arr[i]);
		}
		System.out.println("합계 : "+sum + "평균 : "+ ((double)sum / arr.length)+ " 최대값 : " + max + 
				" 최소값 : "+ min);
	}
	
	
	
	

	public static void main(String[] args) {
		
		int[] arr = {78,123,442,44,35,35,95,68,24,35,28};
		// 메서드 생성
		
		MethodEx02 m2 = new MethodEx02();
		Method06 m6 = new Method06();
		System.out.println("--배열출력--");
		m2.printArr(arr);
		
		//정렬
		System.out.println("--배열(정렬) 출력--");
		m2.sortArray(arr);
		m2.printArr(arr);
		
		System.out.println("--통계 출력--");
		m2.resultPrint(arr);
		
		// makeRandom 메서드 호출 배열 생성 Method06
		// 출력 => 정렬 => 출력
		System.out.println("------");
		
		int[] arr2 = m6.makeRandom();
		m2.printArr(arr2);
		m2.sortArray(arr2);
		System.out.println("정렬 후 출력");
		m2.printArr(arr2);
		
		// day06 패키지에 있는 Method03 클래스 => sum method 호출
		Method03 m3 = new Method03();
		m3.sum(10, 20);
		
		
		
		

	}

}

