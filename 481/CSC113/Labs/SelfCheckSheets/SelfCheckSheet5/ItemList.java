
public class ItemList {

	private Node head;

	public ItemList() {
		head = null;
	}

	public boolean isEmpty() {
		return head == null;
	}

	public int count() {
		if (isEmpty())
			return 0;
		if (head.getNext() == null)
			return 1;
		int count = 1;
		Node current = head.getNext();
		while (current != null) {
			count++;
			current = current.getNext();
		}
		return count;
	}

	public void insertAtFront(Item item) {
		Node temp = new Node(item);
		if (isEmpty())
			head = temp;
		else {
			Node t = head;
			temp.setNext(t);
			head = temp;
		}
	}

	public Boolean insertAfter(Item item, int id) {
		Node After = new Node(item);
		if (isEmpty())
			return false;

		Node current = head;
		while (current != null) {
			if (current.getData().getID() == id) {
				break;
			}

			current = current.getNext();
		}

		if (current == null)
			return false;

		After.setNext(current.getNext());
		current.setNext(After);
		return true;

	}

	public Item searchItem(int ItemID) {
		if (isEmpty())
			return null;
		if (head.getData().getID() == ItemID)
			return head.getData();

		Node current = head;
		while (current != null) {
			if (current.getData().getID() == ItemID)
				return current.getData();
			current = current.getNext();
		}

		return null;

	}

	public Item removeFromBack() {

		if (isEmpty())
			return null;
		if (head.getNext() == null) {
			Node temp = head;
			head = null;
			return temp.getData();
		}
		Node prev=null;
		Node current = head;
		while (current.getNext() != null) {
			prev = current;
			current = current.getNext();
		}
		Node r = current;
		prev.setNext(null);
		current = null;
		return r.getData();
	}

	public void printAll() {
		if (isEmpty()) {
			System.out.println("List is empty!");
		}

		Node current = head;

		while (current != null) {
			System.out.println(current.getData().toString());
			current = current.getNext();
		}

	}

	public Item[] convertToArray() {
		Item m[] = new Item[this.count()];
		Node current = head;
		for (int i = 0; i < m.length; i++) {
			m[i] = current.getData();
			current = current.getNext();
		}
		return m;
	}

}
