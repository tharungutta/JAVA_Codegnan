package DSA_Topics;

public class TraverseCase {

    static class ListNode {
        int val;
        ListNode next;

        ListNode(int val) {
            this.val = val;
        }
    }

    public void traverse(ListNode head) {
        ListNode temp = head;

        while (temp != null) {
            System.out.println(temp.val + " ->");
            temp = temp.next;
        }
    }

    public static void main(String[] args) {
        ListNode l1 = new ListNode(7);
        ListNode l2 = new ListNode(8);
        ListNode l3 = new ListNode(3);
        ListNode l4 = new ListNode(2);

        // Link the nodes
        l1.next = l2;
        l2.next = l3;
        l3.next = l4;
        l4.next = null;

        ListNode head = l1;

        TraverseCase tc = new TraverseCase();
        tc.traverse(head);
    }
}