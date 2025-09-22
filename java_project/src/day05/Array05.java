package day05;

public class Array05 {

	public static void main(String[] args) {
		// 10개의 숫자 값을 가지는 배열 생성
		// 1~50까지의 랜덤 수를 배열에 저장 => 출력
		// 최대,최소,합계,평균 출력
		
		int arr[] = new int[10]; // 배열
		int sum = 0; //합계
		double avg = 0; //평균
		int max = arr[0]; //최대값
		int min = 51; //최소값 //지정하지 않고 랜덤값이기에 최대값을 넣어야함
		
		for(int i = 0; i < arr.length; i++) {
			arr[i] = (int)(Math.random()*50)+1;
			System.out.println(arr[i]);
			max = Math.max(max , arr[i]);
			min = Math.min(min , arr[i]);
			sum += arr[i];
			avg = (double)sum / arr.length;
//				if(max < arr[i]) {
//					max = arr[i];
//				} if(min > arr[i]) {
//					min = arr[i];
//				}
		} 
		System.out.println("랜덤값의 최대값 : " + max);
		System.out.println("랜덤값의 최소값 : " + min);
		System.out.println("랜덤값의 합계 : " + sum);
		System.out.println("랜덤값의 평균 : " + avg);

		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	}

}
