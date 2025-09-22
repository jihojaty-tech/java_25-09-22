package day13;

import java.util.Calendar;
import java.util.Date;

public class Date01 {

	public static void main(String[] args) {
		// 날짜 시간 클래스
		/* Date 클래스 => Depercated(비권장)
		 * / Calendar / LocalDateTime
		 * */
		
		Date date = new Date();
		System.out.println(date);
		System.out.println(date.getDay());
		
		// 객체생성
		Calendar c = Calendar.getInstance();
		
		// 년도 확인
		System.out.println(c.get(Calendar.YEAR));
		int year = c.get(Calendar.YEAR);
		
		// 월만 0~11 로 표현 +1을 붙여야 정상적으로 표현됨
		System.out.println(c.get(Calendar.MONTH)+1);
		int month = c.get(Calendar.MONTH)+1;
		
		// 일수 표현
		System.out.println(c.get(Calendar.DAY_OF_MONTH));
		int day = c.get(Calendar.DAY_OF_MONTH);
		
		// 일요일(1) ~ 토(7)
		System.out.println(c.get(Calendar.DAY_OF_WEEK));
		int week = c.get(Calendar.DAY_OF_WEEK);
		
		// 2025-9-11 (목)
		String weekstr = "";
		switch(week) {
		case 1 : weekstr = "(일)"; break;
		case 2 : weekstr = "(월)"; break;
		case 3 : weekstr = "(화)"; break;
		case 4 : weekstr = "(수)"; break;
		case 5 : weekstr = "(목)"; break;
		case 6 : weekstr = "(금)"; break;
		case 7 : weekstr = "(토)"; break;
		}
		
		// 1년중 지금이 몇일이 지났는지 표현
		System.out.println(c.get(Calendar.DAY_OF_YEAR));
		
		System.out.println(year + "-" + month + "-" + day + weekstr);
		
		int hour = c.get(Calendar.HOUR);
		int min = c.get(Calendar.MINUTE);
		int sec = c.get(Calendar.SECOND);
		System.out.println(year + "-" + month + "-" + day + weekstr + hour + ":"+ min +":"+ sec);
		
		// am_pm => 0(am) 1(pm)
		System.out.println(c.get(Calendar.AM_PM));
		
		// 오후 2:48:19 이런식으로 출력
		int ampm = c.get(Calendar.AM_PM);
		String ampmstr = ampm == 0 ? "오전 " : "오후 ";
		
		System.out.println(year + "-" + month + "-" + day + weekstr + "\n" + 
		ampmstr + hour + ":"+ min +":"+ sec);
	}

}
