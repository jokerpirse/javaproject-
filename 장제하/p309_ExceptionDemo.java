package 장제하;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

public class p309_ExceptionDemo {
	public static void main(String [] args){
		
		FileInputStream fis = null;
		
			try {
				fis = new FileInputStream("hello.txt");
				int c;
				while(( c=fis.read() ) !=-1 )
				{
					System.out.print((char)c);
				}
			
				fis.close();
			} catch (FileNotFoundException e) {
				// TODO Auto-generated catch block
				System.out.print("xxx");
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}

			
			
		
	}
}
