package test;

public class LinkedList<T> {
	
	class Node {
		T info;
		Node next;
		
		public Node(T i, Node n) {
			next = n; info = i;
		}
	}

	Node first = null;
	
	
	public void add(T newData) {
		
		Node newNode = new Node(newData, null);
		
		if (first == null) {
			first = newNode;
		}
		
		else {
			
			Node current = first;
			
			while (current.next != null) {
				
				current = current.next;
			}
			
			current.next = newNode;
		}
	}
	
	public void remove(int i) {
		
	}
	
	public T get(int i) {
		
		return null;
	}
	
	public int size( ) {
		
		return 0;
	}
	
	public String toString() {
		
		String output = "[";
		
		Node current = first;
		
		while (current != null) {
			output += current.info + ", ";
			current = current.next;
		}
		
		return output.substring(0, output.length() - 2) + "]";
	}
	
	public static void main(String[] args) {

		LinkedList<String> names = new LinkedList<String>();
		
		names.add("tommy");
		names.add("hamed");
		names.add("jay");
		
		System.out.println(names);
	}

}
