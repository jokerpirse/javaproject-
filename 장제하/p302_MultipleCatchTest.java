package 장제하;

public class p302_MultipleCatchTest {
	public static void main (String args[]) {
		try {
			int arr [] = new int[5];
			arr [4] = 20/0;
			System.out.println("First print statement in try block");
		}
		
		catch(ArithmeticException e){
			System.out.println("Warning : ArithmeticExceptio");
		}
		
		catch(ArrayIndexOutOfBoundsException e){
			System.out.println("Warning : ArrayIndexOutOfBoundsException");
		}
		
		catch(Exception e){
			System.out.println("Warning : Some Other Exception");
		}
		
		System.out.println("try-catch 블럭 밖");
		
	}

}
