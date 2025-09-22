package day14;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ListEx01 {

	public static void main(String[] args) {
		// 두 배열을 합쳐 하나의 list로 생성
		// 정렬해서 출력
		
		String[] arr1 = {"a", "t", "y", "s", "d"};
		String[] arr2 = {"b", "u", "c", "z", "g"};
		
		List<String> list1 = new ArrayList<>(Arrays.asList(arr1)); // 복사해서 새로운 객체로 만들기
		List<String> list2 = new ArrayList<>(Arrays.asList(arr2)); // 복사해서 새로운 객체로 만들기
		
//		list = Arrays.asList(arr1); // 배열의 값을 연결해서 리스트로 가져오기
		
		// addAll(list) : 모든 요소 추가
		list1.addAll(list2); // list1에 list2 값을 추가한다 // for문 돌릴 필요 없이 list index번지를 싹 다 넣음
		System.out.println(list1);
		
		
//		for(int i = 0; i < arr1.length; i++) {
//			list.add(arr1[i]);
//		}
//		for(int i = 0; i < arr2.length; i++) {
//			list.add(arr2[i]);
//		}
//		
//		// 알파벳 순 오름차순
//		Collections.sort(list);
//		System.out.println(list);
		
		
		}

	}