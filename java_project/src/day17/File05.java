package day17;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public class File05 {
	
	public static void main(String[] args) throws IOException {
		// test.txt 파일을 읽어들여 map 저장
		/* 명단 출력 / 합계 / 평균 출력
		 * 점수가 80점 이상인 학생의 명단과 인원수 출력
		 * 
		 * 읽어들이는 파일은 모두 String
		 * 계산을 위해서는 변환이 필요
		 * Integer.parseInt()
		 * */
		
		BufferedReader br = new BufferedReader(new FileReader("D:\\web_0826_kmw\\memo\\test.txt"));
		Map<String,String> map = new HashMap<>();
		int sum = 0;
		int cnt = 0;
		
		while(true) {
			String line = br.readLine(); // 한 라인으로 읽어들이기
			if(line == null) {
				break;
			}
			
			//subString으로 처리하는 방법
//			String name = line.substring(0, line.indexOf(" "));
//			int score = Integer.parseInt(line.substring(line.indexOf(" ")+1));
//			map.put(name, score);
			
			// String 배열로 처리하는 방법
			String[] arr = line.split(" ");
			map.put(arr[0], arr[1]);

		}
		br.close();
		
		System.out.println("====학생 명단====");
		for(String s : map.keySet()) {
			String value = map.get(s);
			sum += Integer.parseInt(value);
			System.out.println("이름 : " + s + " \t점수 : " + map.get(s) + "점");
		}
		System.out.println("=====합계=====");
		System.out.println("합계 : " + sum + "점");
		System.out.println("=====평균=====");
		System.out.println("평균 : " + ((double)sum / map.size()) + "점");
		
		System.out.println("======점수 80점 이상 학생명단======");
		for(String s : map.keySet()) {
			String value = map.get(s);		
			if(Integer.parseInt(value) >= 80) {
				System.out.println("점수가 80점 이상인 학생 =>  이름 : " + s + " \t점수 : " + map.get(s) + "점");
				cnt++;
			}
		}
		System.out.println("=====점수가 80점이상 학생 인원수=====");
		System.out.println("점수가 80점 이상인 학생 인원 수 : " + cnt+ "명");
		
		
	}
	
}
