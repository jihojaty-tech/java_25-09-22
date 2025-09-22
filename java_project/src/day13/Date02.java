package day13;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class Date02 {

	public static void main(String[] args) {
		
		// LocalDateTime
		LocalDateTime today = LocalDateTime.now(); // 현재 시점 리턴
		System.out.println(today);
		System.out.println(today.getYear()); // 년도만 출력
		
		// 객체를 String으로 변환 toString()
		String date = today.toString();
		System.out.println(date);
		System.out.println(date.substring(0,date.indexOf("T")));
		
		// 년월일만 표현
		LocalDate today2 = LocalDate.now();
		System.err.println(today2);
		
		System.out.println();
		
		// yyyy(년도표현 2자리만 표현 하고 싶다면 yy 소문자) MM(월은 대문자,소문자면 min으로 표현) dd(일) hh:mm:ss(시분초)
		DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyyy/MM/dd hh:mm:ss");
		System.out.println(dtf.format(today));
		
		LocalDateTime birth = LocalDateTime.of(2003, 9, 23, 2, 14); // 날짜 생성
		System.out.println(dtf.format(birth));
		
		LocalTime time = LocalTime.now();
		System.out.println(time);
	}

}
