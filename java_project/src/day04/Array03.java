package day04;

public class Array03 {

	public static void main(String[] args) {
		// arr배열의 최대값, 최소값, 합계 ,평균 출력
		
		int arr[] = {90,49,80,60,77,69,51,40,50,101,49};
//		System.out.println(arr.length); // 11개의 길이값
		
		int sum = 0; //합계
		double avg = 0; //평균
		int max = arr[0]; //최대값 입력받는다면 유효값 중에 가장 큰 값 
		int min = arr[0]; //최소값 입력받는다면 유효값 중에 가장 작은 값 

		// length = 11 /index = 0~10 length가 항상 1 더 많기에 조심
		for(int i = 0; i <arr.length; i++) {
			if(max < arr[i]) {
				max = arr[i];
			}
			if(min > arr[i]) {
				min = arr[i];
			}
			sum += arr[i];
//			avg = (double)sum/arr.length; // 여기 들어가도 값이 달라지진 않지만 for문으로 계속 돌아가서 비효율적임
		}
		avg = (double)sum/arr.length;
		System.out.println("최대값 : "+max);
		System.out.println("최소값 : "+ min);
		System.out.println("합계 : "+sum);
		System.out.println("평균 : "+ avg);
		
		//Math.max , min으로 최대값,최소값 구하기
		for(int i = 0; i <arr.length; i++) {
			max = Math.max(max, arr[i]);
			min = Math.min(min, arr[i]);
			sum += arr[i];
//			avg = (double)sum/arr.length; // 여기 들어가도 값이 달라지진 않지만 for문으로 계속 돌아가서 비효율적임
		}
		avg = (double)sum/arr.length;
		System.out.println("최대값 : "+max);
		System.out.println("최소값 : "+ min);
		System.out.println("합계 : "+sum);
		System.out.printf("avg : %.2f", avg); //소수점을 2개만 나타내는 방법
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	}

}
