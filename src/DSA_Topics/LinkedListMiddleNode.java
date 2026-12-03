package DSA_Topics;

// To find the middle node in the given LINKED LIST

public class LinkedListMiddleNode {
    public ListNode middleNode(ListNode head) {
    	
    	ListNode slowptr = head;
    	ListNode fastptr = head;
    	
    while(fastptr != null && fastptr.next != null) {
    	// move slowptr 1 step forward
    	slowptr = slowptr.next;
    	// mow fastptr 2 steps forward
    	fastptr = fastptr.next.next;
    }
    
    return slowptr;
    }
    public static void main(String[] args) {
    	
		ListNode l1 = new ListNode(2);
		ListNode l2 = new ListNode(4);
		ListNode l3 = new ListNode(5);
		ListNode l4 = new ListNode(7);
		ListNode l5 = new ListNode(3);
		
		
		// connecting the node
		l1.next = l2;
		l2.next = l3;
		l3.next = l4;
		l4.next = l5;
		l5.next = null;
		
		ListNode head = l1;
		LinkedListMiddleNode md = new LinkedListMiddleNode();
		ListNode mid  = md.middleNode(head);
		System.out.println(mid.val);
	}
}
