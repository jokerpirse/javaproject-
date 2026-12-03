package 장제하;

class Class1
{
	void test()
	{
		System.out.println("1");
	}
}

class Class2
{
	void test()
	{
		System.out.println("2");
	}
	
}

class p289_IsTest {
	static void test(Object o) {
		Class1 ob1;
		Class2 ob2;
		
		//if (o instanceof Class1) {
			System.out.println("o is Class1");
			ob1 = (Class1)o;
			ob1.test();
		//}
		
		//else if (o instanceof Class2) {
			System.out.println("o is Class2");
			ob2 = (Class2)o;
			ob2.test();
		//}
		
		//else
		{
			System.out.println("o is neither Class1 nor Class2.");
		}
	}
	
	public static void main (String[] args)
	{
		Class1 c1 = new Class1();
		Class2 c2 = new Class2();
		test(c1);//1
		test(c2);//2
		test("a string");//3
	}

}
