package 장제하;

public class p297_FinallyTest {
	public static void main (String arg[]) {
		try {
			
			System.out.println("First statement of try block");
			int num = 3/0;
			System.out.println(num);
			
		}
		
		catch (ArithmeticException e) {
			System.out.println("ArithmeticException");
		}
		
		finally {
			System.out.println("Finally 블록 내....");
		}

		System.out.println("try - catch 블럭 밖....");
	}

}
