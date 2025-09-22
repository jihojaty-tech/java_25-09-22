package day05;

public class ArrayEx02 {

	public static void main(String[] args) {
		// 그림파일만 출력 확장자가 jpg,png 일때 출력
		
		String[] fileName = { "이것이자바다.java","java의정석.java","Array.txt","arrayjpg.java",
				"String.Png","StringMethod.jpg","ArrayMethod.java","method.png","javamethod.jpg"};
		
		int cnt = 0;
		for(int i =0; i < fileName.length; i++) {
			String str = fileName[i].substring(fileName[i].lastIndexOf(".")+1);
		 if(str.toLowerCase().equals("jpg".toLowerCase()) || str.toLowerCase().equals("png".toLowerCase())) {
			System.out.println(fileName[i]);
			cnt++;
	
		}
		 if(cnt ==0) {
			 System.out.println("그림파일이 없습니다");
		 }
		}
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		

	}

}
