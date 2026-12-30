
public class Node {
	private Item Data;
	private Node next;

	public Node(Item item) {

		Data = item;
		next = null;

	}

	public Item getData() {
		return Data;
	}

	public void setData(Item data) {
		Data = data;
	}

	public Node getNext() {
		return next;
	}

	public void setNext(Node next) {
		this.next = next;
	}
	
	

}
