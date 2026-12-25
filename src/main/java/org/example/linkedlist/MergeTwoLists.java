package org.example.linkedlist;

public class MergeTwoLists {

    public static void main(){
        ListNode n1 = new ListNode(-9);
        n1.next = new ListNode(3);
//        n1.next.next = new ListNode(4);

        ListNode n2 = new ListNode(5);
        n2.next = new ListNode(7);
//        n2.next.next = new ListNode(4);


//        mergeUnsortedArrays(n1,n2);

//        ListNode output = mergeUnsortedArrays(n1,n2);
        ListNode output = mergeTwoLists1(n1,n2);
//        ListNode output = mergeTwoLists(n1,n2);
        while (output!=null){
            System.out.println(output.val);
            output=output.next;
        }
    }


    public static ListNode mergeTwoLists1(ListNode list1, ListNode list2) {
        if((list1==null && list2==null)|| (list1!=null && list2==null)) return list1;
        else if (list1 == null) {
            return list2;
        }
        else {
            // val = 0 and next = null
            ListNode dummy = new ListNode();
            ListNode current = dummy;
            while (list1!=null && list2!=null){
                if(list1.val<= list2.val){
                    current.next= list1;
                    list1=list1.next;
                }else {
                    current.next = list2;
                    list2=list2.next;

                }
                current=current.next;
//                System.out.println(result.val);
            }
            if (list1!=null){

                    current.next=list1;

            }
            else {
                    current.next=list2;

            }
            return dummy.next;
        }

    }
    // Worst algorithm I have thought of!! Can not implement using this
    public static ListNode mergeUnsortedArrays(ListNode list1, ListNode list2){
        if(list1==null && list2==null) return list1;
        else if (list1==null && list2!=null) {
            return list2;
        }
        else if (list1!=null && list2==null) {
            return list1;
        }
        else{
            while (list1.next!=null){
                System.out.println(list1.val);
                if(list1.next.val == list2.val){
                    ListNode temp1 = list1.next;
                    list1.next = list2;
                    list2=temp1;
                    list1=list1.next;


                } else if (list1.next.val< list2.val) {
                    list1 = list1.next;

                }else {
                    ListNode temp1 = list1.next;
                    list1.next = list2;
                    list2=temp1;
                    list1=list1.next;
                }

            }
            while (list2!=null){
                list1.next=list2;
                list2=list2.next;
            }

            return list1;
        }
    }

    public static ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        if (list1==null & list2==null){
            return list1;
        }
        else if(list1==null){
            return list2;
        }else if(list2==null){
            return list1;
        }
        ListNode temp = new ListNode();

        while (list1!=null ){
//            if(list1.next!=null){
//                temp=list1.next;
//                list1.next=list2;
//                list2=temp;
//                list1=list1.next;
//            }

            if(list1.val== list2.val){
                temp=list1.next;
                list1.next=list2;
                list2=temp;
            }
            else if(list1.val< list2.val){
                temp=list1.next;
                list1.next=list2;
                list2=temp;

            }else{
                temp=list1.next;
                list1.next=list2;
                list2=temp;
            }

            list1=list1.next;
        }

        return list1;
    }


}
