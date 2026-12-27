package org.example.linkedlist;

public class RemoveLinkedListElements {
    public static void main(String[] args){
        ListNode head = new ListNode(1);
        head.next = new ListNode(2);
        head.next.next = new ListNode(6);
        head.next.next.next = new ListNode(6);
        head.next.next.next.next = new ListNode(5);
        head.next.next.next.next.next = new ListNode(6);

        ListNode output = removeElement(head,6);
        while (output!=null){
            System.out.println(output.val);
            output=output.next;
        }
    }

    public static ListNode removeElement(ListNode list,int v) {
        ListNode dummy = new ListNode(-1);
        dummy.next = list;


        while (list!=null){
            if (list.val!=v){
                list=list.next;
            }
            else {
               ListNode temp = list.next;
               list=temp;

            }
        }

        return dummy.next;
    }
}
