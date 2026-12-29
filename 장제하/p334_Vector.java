package 장제하;

import java.util.*;

public class p334_Vector {
	public static void main(String[] args) {
	
	Vector<String> v= new Vector<String>();
	
	v.add("aaa");
	v.addElement("bbb");
	v.addElement("ccc");
	
	Enumeration<String> e=v.elements(); //iterator와 같다.
	while(e.hasMoreElements()) {
		System.out.println(e.nextElement());
	}
	
	}
}
