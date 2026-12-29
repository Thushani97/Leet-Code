package org.example.linkedlist;

public class RemoveDuplicates {
    public static void main(String[] args){
        ListNode head = new ListNode(1);
        head.next = new ListNode(1);
        head.next.next = new ListNode(6);
        head.next.next.next = new ListNode(6);

        ListNode output = deleteDuplicates(head);
        while (output!=null){
            System.out.println(output.val);
            output=output.next;
        }

    }
    public static ListNode deleteDuplicates(ListNode head) {
        ListNode dummy = new ListNode(-1);
        dummy.next = head;
        ListNode current;

        while (head!=null){
            int value = head.val;
            current=head;
            while (head!=null && head.val==value){
                head=head.next;
            }
            current.next=head;
        }
        return dummy.next;
    }
}
