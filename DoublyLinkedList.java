public class DoublyLinkedList {
    private Node begin;
    private Node tail;
    private int size;

    DoublyLinkedList() {
        begin = null;
        tail = null;
        size = 0;
    }

    public void insertValue(int data) {
        Node node = new Node(data);

        if (begin == null) {
            this.begin = node;
            this.tail = node;
        }else{
            this.tail.next = node;
            node.prev = this.tail;
            this.tail = node;
        }
        size++;
    }

    public void deleteValue(int data) {
        if (begin == null) {
            return;
        }

        Node node = this.begin;

        while (node.data != data) {
            if (node.next == null) {
                return;
            }
            node = node.next;
        }

        if (node.prev == null) {
            this.begin = node.next;
        } else {
            node.prev.next = node.next;
        }
        if (node.next == null) {
            this.tail = node.prev;
        } else {
            node.next.prev = node.prev;
        }
        size--;
    }

    public void printList() {
        Node node = this.begin;

        while (node != null) {
            System.out.println(node.data);
            node = node.next;
        }
    }

    public int getSize() {
        return this.size;
    }
}
