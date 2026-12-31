package 장제하;

import java.util.Queue;
import java.util.PriorityQueue;
import java.util.Random;
import java.util.Comparator;

public class p340_QueueTest {
	 public static void main(String[] args) {
	        Queue<Integer> integerPriorityQueue = new PriorityQueue<Integer>(5);
	        Random rand = new Random();

	        for (int i = 0; i < 5; i++) {
	            integerPriorityQueue.add(new Integer(rand.nextInt(100)));
	        }

	        for (int i = 0; i < 5; i++) {
	            Integer in = integerPriorityQueue.poll();
	            System.out.println("Processing Integer:" + in);
	        }

	        Queue<String> stringPriorityQueue = new PriorityQueue<String>(3);

	        stringPriorityQueue.add("def");
	        stringPriorityQueue.add("abc");
	        stringPriorityQueue.add("fff");

	        for (int i = 0; i < 3; i++) {
	            String in = stringPriorityQueue.poll();
	            System.out.println("Processing String:" + in);
	        }
	        
	        

	        class Cat {
	            int size;

	            public Cat(int size) {
	                this.size = size;
	            }

	            public int getSize() {
	                return size;
	            }

	            @Override
	            public String toString() {
	                return "Cat size: " + size;
	            }
	        }
	        
	        Queue<Cat> catPriorityQueue = new PriorityQueue<Cat>(3);
	        catPriorityQueue.add(new Cat(5));
	        catPriorityQueue.add(new Cat(3));
	        catPriorityQueue.add(new Cat(7));
	        
	        final Comparator<Cat> idComparator = new Comparator<Cat>() {
	        	public int compare (Cat c1,Cat c2) {
	        		return c1.size-c2.size;
	        	}
	        };
	        
	        Queue<Cat> catPriorityQueue1 = new PriorityQueue<Cat>(3,idComparator);
	        catPriorityQueue1.add(new Cat(5));
	        catPriorityQueue1.add(new Cat(3));
	        catPriorityQueue1.add(new Cat(7));
	        for (int i=0; i<3; i++) {
	        	Cat in = catPriorityQueue1.poll();
	        	System.out.println("Processing Cat:"+in);
	        }
	 }
}

