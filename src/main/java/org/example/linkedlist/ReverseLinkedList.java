package org.example.linkedlist;

import java.util.ArrayList;
import java.util.List;

public class ReverseLinkedList {

    public static void main(String[] args){
        ListNode head = new ListNode(1,
                new ListNode(2,
                        new ListNode(3,
                                new ListNode(4,
                                        new ListNode(5)))));

//        reverseLinkedListV1(head);
        ListNode output = reverseLinkedListV2(head);
        while (output!=null){
            System.out.println(output.val);
            output=output.next;
        }
    }
    public static ListNode reverseLinkedListV2(ListNode head) {

        ListNode pre = null;
        ListNode current = head;
        while (current!=null){
            ListNode next = current.next; // save the forwarding array
            current.next = pre; // reverse the list
            pre = current;

            current = next;
        }
        return pre;

    }
//    Used an extra memory
    public static ListNode reverseLinkedListV1(ListNode list) {
        List<Integer> list1 = new ArrayList<>();

        while (list!=null){
            list1.add(list.val);
            list=list.next;
        }
        ListNode listNode = new ListNode();
        for (int i = list1.size()-1; i >=0 ; i--) {
            listNode.val=list1.get(i);
            System.out.println(listNode.val);
        }
        return listNode;
    }
}
