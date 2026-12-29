package 장제하;

import java.util.*;

public class p338_UserExceptionTest {
	public static void main(String[] args) {
		
		LinkedList <String> stack = new LinkedList<String>();
		
		stack.push("aaa");
		stack.push("bbb");
		
		System.out.println("Stack : " + stack);
		
		String s = stack.pop();
		
		System.out.println(s+"가 팝업됨");
		System.out.println("Stack : " + stack);
		
		
		LinkedList <String> queue = new LinkedList<String>();
		
		queue.offer("ccc");
		queue.offer("ddd");
		
		System.out.println("Queue : " + queue);
		
		String ss = queue.poll();
		
		System.out.println(ss+"가 반환 및 제거됨");
		System.out.println("Queue : " + queue);
		
		
		LinkedList <String> list = new LinkedList<String>();
		
		list.add("eee");
		list.add("fff");
		list.add(0,"ggg");
		System.out.println("List : " + list);
		
		String sss = list.remove(1);
		System.out.println(sss+"가 제거됨");
		
		String t = list.get(1);
		System.out.println("인덱스 1 위치의 값은 " + t);
		System.out.println("List : " + list);
		
		
	}
}
