package 장제하;

public class p316_UserExceptionTest {
	public static void main(String[] args) {
		p316_UserExceptionTest es = new p316_UserExceptionTest();
		try {
			es.displayMymsg();
		} catch (p316_MyException e) {
			System.err.println("i="+e.getMessage());
		}
	}
	
	public void displayMymsg() throws p316_MyException
	{
		for (int i =8; i>0; i--) 
		{
			System.out.println("i="+i);
			if (i==3) {
				throw new p316_MyException("사용자정의 예외");
			}
		}
	}

}
