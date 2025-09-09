package list;

import java.util.Set;
import java.util.TreeSet;

public class Solution {

    static ListNode head = null;
    static ListNode tail = null;

    public static ListNode deleteDuplicates(ListNode node) {
        ListNode traverse = node;
        Set<Integer> unique = new TreeSet<>();
        Set<Integer> deleted = new TreeSet<Integer>();
        while (traverse != null) {
            if (unique.contains(traverse.val) || deleted.contains(traverse.val)) {
                unique.remove(traverse.val);
                deleted.add(traverse.val);
            } else
                unique.add(traverse.val);
            traverse = traverse.next;
        }


        for (Integer val : unique) {
            insert(val);
        }
        return head;
    }

    public static void insert(int val) {

        if (head == null) {
            head = new ListNode(val);
            tail = head;
            return;
        }

        tail.next = new ListNode(val);
        tail = tail.next;
    }

    public static void main(String[] args) {
        ListNode head = new ListNode(1);
        head.next = new ListNode(1);
        head.next.next = new ListNode(2);
        head.next.next.next = new ListNode(3);
//        head.next.next.next.next = new ListNode(4);
//        head.next.next.next.next.next = new ListNode(4);
//        head.next.next.next.next.next.next = new ListNode(5);
        ListNode unique = deleteDuplicates(head);
        System.out.println(unique);
    }
}