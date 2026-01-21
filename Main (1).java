class Node {
    int data;
    Node next;

    Node(int data) {
        this.data = data;
        this.next = null;
    }
}

class SinglyLinkedList {
    Node head;
    void insertAtBeginning(int data) {;
        Node newNode = new Node(data);//5
        newNode.next = head;//10
        head = newNode;//5
    }
    void insertAtMiddle(int data, int position) {
        Node newNode = new Node(data);//30
        Node temp = head;//5

        for (int i = 1; i < position; i++) {
            temp = temp.next;//20
        }

        newNode.next = temp.next;
        temp.next = newNode;//30
    }
    void insertAtEnd(int data) {
        Node newNode = new Node(data);

        if (head == null) {
            head = newNode;//20
            return;
        }

        Node temp = head;//10
        while (temp.next != null) {//yes
            temp = temp.next;
        }
        temp.next = newNode;//20
    }
    void display() {
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }
        System.out.println("null");
    }
}

class Main {
    public static void main(String[] args) {
        SinglyLinkedList list = new SinglyLinkedList();

        list.insertAtEnd(10);
        list.insertAtEnd(20);
        list.insertAtBeginning(5);
        list.insertAtMiddle(30, 3);

        list.display();
    }
}