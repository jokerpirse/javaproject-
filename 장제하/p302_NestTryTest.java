package 장제하;

public class p302_NestTryTest {
	public static void main (String args[]) {
		try {//1
			try {//2
			System.out.println("내부 try 블록1");//3
			int b = 5/0;//4
			System.out.println(b);
			}
		
			catch(ArithmeticException e1) {//5
				System.out.println("내부 catch문1");//6
			}		
		
			try {//7
				System.out.println("내부 try 블록2");//8
				int b = 5/0;//9
				System.out.println(b);
			}
		
			catch(ArrayIndexOutOfBoundsException e){
				System.out.println("내부 catch문2");
			}
		
			System.out.println("내부 try-catch 블럭 밖...");
		
		}
		
		catch(ArithmeticException e3) {
			System.out.println("Arithmetic Exception");//10
			System.out.println("바깥 catch문1");//11
		}
		
		catch(ArrayIndexOutOfBoundsException e4) {
			System.out.println("ArrayIndexOutOfBoundsException");
			System.out.println("바깥 catch문2");
		}
		
		catch(Exception e5){
			System.out.println("Exception");
			System.out.println("바깥 catch문3");
		}
		
		System.out.println("바깥 try-catch 블럭 밖...");//12
	}
}
