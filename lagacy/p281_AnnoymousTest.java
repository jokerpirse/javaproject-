package 장제하;

interface Greeting{
	String message();
}

public class p281_AnnoymousTest {
	public void display(Greeting g) {
		
		System.out.println(g.message());
	}
	
	public static void main(String args[]) {
		p281_AnnoymousTest ob = new p281_AnnoymousTest();
		
		int num=13;
		ob.display(new Greeting() {
			
			@Override
			public String message() {
				// TODO Auto-generated method stub
				return num+"..";
			}
		});
	
//	ob.display(new Greeting(){
//		public String message() {
//			return "안녕하세요.";
//					
//		}
//	});
	}
}
