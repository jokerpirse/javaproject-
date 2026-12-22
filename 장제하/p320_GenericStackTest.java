package 장제하;

class MyStack<T> {
	final int size;
	T[] items;
	int top;

	public MyStack() {
		this(10);
	}

	public MyStack(int s) {
		size = s > 0 ? s : 10;
		items = (T[]) new Object[size];
		top = -1;
	}

	public void Push(T item) {
		if (top == size - 1)
			throw new FullException("스택이 꽉 차있어 " + item + "을 집어넣을 수 없습니다");
		items[++top] = item;
	}

	public T Pop() {
		if (top == -1)
			throw new EmptyException("스택이 비어 있어 항목을 끄집어 낼 수 없습니다.");
		return items[top--];
	}
}

class FullException extends RuntimeException {
	public FullException() {
		this("스택 꽉 참");
	}

	public FullException(String exception) {
		super(exception);
	}
}

class EmptyException extends RuntimeException {
	public EmptyException() {
		this("스택 빔");
	}

	public EmptyException(String exception) {
		super(exception);
	}
}

public class p320_GenericStackTest {
	public static void main(String[] args) {
		MyStack<Integer> stack/* 변수선언 */ = new MyStack<Integer>(5);
		try {// catch 만들어야 함

			for (int a = 0; a < 10; a++) {
				stack/* 변수 */.Push(3);
			}
			int x = stack/* 변수 */.Pop();
			System.out.println(x);
		}
		catch (FullException e) {
			System.err.println(e.getMessage());

		}
		catch (EmptyException e) {
			System.err.println(e.getMessage());

		}

	}
}
