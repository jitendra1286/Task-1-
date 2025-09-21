
/*class Node {
    int data;
    Node next;

     Node(int data) {
        this.data = data;
        this.next = null;
    }
}


class LinkedList {
    Node head;


    public void insert(int data) {
        Node newNode = new Node(data);


        if(head == null) {
            head = newNode;
            return;

        }
      Node temp = head;
      while (temp.next != null) {

        temp = temp.next;
      }
        temp.next = newNode;
    }

    public void display() {
      Node temp = head;

      if(temp == null) {
        System.out.println("Linkedlist is empty !");
        return;
      }

      System.out.println("Linked list: ");

      while (temp != null) {
        System.out.println(temp.data + " -> ");
        temp = temp.next;
      }
      System.out.println("null");
    }
}

public class jitu {
    public static void main(String[] args) {
        LinkedList list = new LinkedList<>();

        list.insert(10);
        list.insert(20);
        list.insert(30);
        list.insert(40);
        list.insert(50);

        list.display();
    }

}*/

