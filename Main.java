public class Main {
    public static void main(String[] args) {
        DoublyLinkedList list = new DoublyLinkedList();
        list.insertValue(1);
        list.insertValue(2);
        list.insertValue(3);
        list.deleteValue(3);
        list.printList();

        System.out.println("Size: " + list.getSize());
    }
}
