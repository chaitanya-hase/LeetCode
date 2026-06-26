import java.util.*;

class Node{
    int data;
    Node next;

    Node(int data){
        this.data = data;
        next = null;
    }
}

class Insert{
    Node head;

    public void insert(int data, int pos){

        Node newnode = new Node(data);

        // insert at beginning
        if(pos == 1){
            newnode.next = head;
            head = newnode;
            return;
        }

        Node temp = head;

        // move to (pos-1) node
        for(int i = 1; i < pos - 1; i++){
            if(temp == null){
                System.out.println("Invalid position");
                return;
            }
            temp = temp.next;
        }

        if(temp == null){
            System.out.println("Invalid position");
            return;
        }

        newnode.next = temp.next;
        temp.next = newnode;
    }

    public void printList(){
        Node temp = head;
        while(temp != null){
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }
        System.out.println("null");
    }
}

public class LinkedList{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        Insert in = new Insert();

        // create initial list
        System.out.println("Enter number of elements:");
        int n = sc.nextInt();

        System.out.println("Enter elements:");
        for(int i = 0; i < n; i++){
            int val = sc.nextInt();
            in.insert(val, i + 1); // insert at end
        }

        // insert new element
        System.out.println("Enter data and position:");
        int data = sc.nextInt();
        int pos = sc.nextInt();

        in.insert(data, pos);

        in.printList();
    }
}