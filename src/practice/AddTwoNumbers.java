package practice;

public class AddTwoNumbers {
    public static void main(String[] args) {
        // Create l1 = 2 -> 4 -> 3
        ListNode l1 = new ListNode(2);
        l1.next = new ListNode(4);
        l1.next.next = new ListNode(3);

        // Create l2 = 5 -> 6 -> 4
        ListNode l2 = new ListNode(5);
        l2.next = new ListNode(6);
        l2.next.next = new ListNode(4);

        ListNode res = addNodes(l1, l2);
        while(res != null){
            System.out.print(res.val + " ");
            res = res.next;
        }
    }

    private static ListNode addNodes(ListNode l1, ListNode l2) {
        ListNode dummy = new ListNode(0);
        ListNode res = dummy;
        int carry = 0;
        while(l1 != null || l2 != null || carry != 0){
            int num1 = l1 != null? l1.val: 0;
            int num2 = l2 != null? l2.val: 0;
            int sum = num1+num2+carry;
            carry = sum/10;
            sum = sum %10;
            ListNode curr = new ListNode(sum);
            res.next = curr;
            res = res.next;
            if(l1!= null) l1=l1.next;
            if(l2!=null) l2=l2.next;
        }

        return dummy.next;
    }
}
