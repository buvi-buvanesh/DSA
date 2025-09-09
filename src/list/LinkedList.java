package list;

public class LinkedList {

    class Node{
        int value;
        Node next;

        Node(int value){
            this.value=value;
        }
    }
    private Node head;
    private Node tail;
    private int length;

    LinkedList(int value){
        Node newNode=new Node(value);
        head=newNode;
        tail=newNode;
        length=1;
    }

    public void printList(){
        Node temp=head;
        while (temp != null) {
            System.out.println(temp.value);
            temp=temp.next;
        }
    }

    public void getHead(){
        System.out.println("Head: "+head.value);
    }

    public void getTail(){
        System.out.println("tail: "+tail.value);
    }

    public void getLength(){
        System.out.println("Length: "+length);
    }


    public void append(int value){
       Node node=new Node(value);
       if(length==0){
           head=node;
           tail=node;
       }
       else {
           tail.next=node;
           tail=node;
       }
        length++;
    }

    public Node removeLast(){
        if(length==0)
            return null;
        Node temp=head;
        Node pre=head;
        while(temp.next!=null){
            pre=temp;
            temp=temp.next;
        }
        tail=pre;
        tail.next=null;
        length--;
        if(length==0){
            head=null;
            tail=null;
        }
        return temp;
    }

    public void prepend(int value){
        Node newNode=new Node(value);
        if (length==0){
            head=newNode;
            tail=newNode;
        }
        newNode.next=head;
        head=newNode;
        length++;
    }

    public Node removeFirst(){
        Node temp=head;
        head=head.next;
        temp.next=null;
        length--;
        if(length==0){
            tail=null;
        }
        return temp;
    }

    public Node get(int index){
        Node temp=head;
        if(index<0 && index>=length)
            return null;
        for (int i = 0; i < index; i++) {
            temp=temp.next;
        }
        return temp;
    }

    public boolean set(int index,int value){
        Node temp=get(index);
        if(temp!=null){
        temp.value=value;
        return true;
        }
        return false;
    }

    public boolean insert(int index,int value){
        if(index>0 || index>=length)
            return false;
        if(index==length){
            append(value);
            return true;
        }
        if(index==0) {
            prepend(value);
            return true;
        }
        Node newNode=new Node(value);
        Node temp=get(index-1);
        newNode.next=temp.next;
        temp.next=newNode;
        return true;

    }

    public Node remove(int index){
        if(index<0 || index<=length)
            return null;
        if(index==0)
          return   removeFirst();
        if(index==length)
          return  removeLast();
        Node prev=get(index-1);
        Node temp=prev.next;
        prev.next=temp.next;
        temp.next=null;
        return temp;
    }

    public void reverse(){
        Node temp=head;
        head=tail;
        tail=temp;
        Node after=temp.next;
        Node before=null;
        for (int i = 0; i <length ; i++) {
            after=temp.next;
            temp.next=before;
            before=temp;
            temp=after;
        }
    }


    public static void main(String[] args) {
        LinkedList linkedList=new LinkedList(3);
        linkedList.append(4);
        linkedList.append(6);
        linkedList.getHead();
        linkedList.getTail();
        linkedList.getLength();
        System.out.println( linkedList.removeLast().value);
        linkedList.prepend(9);
        linkedList.removeFirst();
        linkedList.set(0,10);
        linkedList.remove(1);
        linkedList.printList();
    }
}
