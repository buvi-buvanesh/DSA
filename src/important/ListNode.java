package important;

import java.util.ArrayList;
import java.util.List;

public class ListNode {
      int val;
      ListNode next;
      ListNode() {}
      ListNode(int val) { this.val = val; }
      ListNode(int val, ListNode next) { this.val = val; this.next = next; }
  }

class Solution {

           //add two numbers
//    public static ListNode addTwoNumbers(ListNode l1, ListNode l2) {
//        ListNode temp=new ListNode(0);
//        ListNode head=temp;
//        int carry=0;
//        while(l1!=null && l2!=null){
//            int value=l1.val+l2.val+carry;
//            carry=value/10;
//            temp.next=new ListNode(value%10);
//            temp=temp.next;
//            l1=l1.next;
//            l2=l2.next;
//        }
//        while(l1.next!=null){
//            int value=l1.val+carry;
//            carry=value/10;
//            temp.next=new ListNode(value%10);
//            temp=temp.next;
//            l1=l1.next;
//        }
//        while(l2.next!=null){
//            int value=l2.val+carry;
//            carry=value/10;
//            temp.next=new ListNode(value%10);
//            temp=temp.next;
//            l2=l2.next;
//        }
//        return head.next;
//    }


    //odd even list

//    public static ListNode oddEvenList(ListNode head) {
//        ListNode temp=head;
//        List <Integer>oddlist=new ArrayList<>();
//        List <Integer>evenList=new ArrayList<>();
//        int count=1;
//        while(temp!=null){
//           if(count%2==0){
//               evenList.add(temp.val);
//           }
//           else{
//               oddlist.add(temp.val);
//           }
//           count++;
//           temp=temp.next;
//        }
//        temp=head;
//        oddlist.addAll(evenList);
//        int i=0,j=oddlist.size();
//        while (temp!=null&&i<j){
//            temp.val=oddlist.get(i++);
//            temp=temp.next;
//        }
//        return head;
//    }

    public static ListNode deleteMiddle(ListNode head) {
        List<Integer>a=new ArrayList<>();
        ListNode temp=head;
        while(temp!=null){
            a.add(temp.val);
            temp=temp.next;
        }

        int middle=a.size()/2;
        a.remove(middle);
        int i=0,j=a.size();
        temp=head;
        while (temp!=null&&i<j-1){
            temp.val= a.get(i++);
            temp=temp.next;
        }

        if (temp != null) {
            temp.next = null;
        }

        return head;
    }


    public static void main(String[] args) {
        ListNode l1 = new ListNode(2, new ListNode(4, new ListNode(3,new ListNode(5,new ListNode(6)))));

        // Create second linked list: [5, 6, 4]
        ListNode l2 = new ListNode(5, new ListNode(6, new ListNode(4)));

        // Call the addTwoNumbers method
//        ListNode result = addTwoNumbers(l1, l2);

        //callodd even

        ListNode result=deleteMiddle(l1);
    }

}