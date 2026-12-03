package 장제하;

public class p293_BoxingUnBoxingTest {
	public static void main (String[] args) {
		int val = 30;
		Integer i0b = Integer.valueOf(val);
		Integer j0b = val;
		
		System.out.println(val + " " + i0b + " " + j0b);
		
		Integer ob = new Integer(5);
		int i = ob.intValue();
		int j = ob;
	
		System.out.println(ob + " " + i + " "+j);
	
	
	}

}
