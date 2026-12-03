package 장제하;

interface MyInterface{
	public void test();
}



public class p280_AnonymousTest {
	public static void main (String[] args) {
		MyInterface inner = new MyInterface () {
		public void test() {
			System.out.println("테스트입니다.");
			}
		};
		inner.test();
	}
}
