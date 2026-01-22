package DS.linkedlist;

public class SinglyLinkedListImpl {

    private Node head;
    private int size;

    public SinglyLinkedListImpl(){
        this.head = null;
        this.size = 0;
    }

    // 1. Add element at beginning

    public void addFirst(int data){

        Node newNode = new Node(data);
        newNode.next = head;
        head = newNode;
        size++;
    }

    // 2. Add element at end

    public void addAtLast(int data){

        Node newNode = new Node(data);

        if(head == null)
            head = newNode;
        else{
            Node curr = head;
            while(curr.next != null)
                curr = curr.next;
            curr.next = newNode;
        }

        size++;
    }

    // 3. Delete first node

    public int deleteFirst(){

        int data = 0;

        if(head != null) {

            data = head.data;
            head = head.next;
        }

        size--;
        return data;
    }

}
