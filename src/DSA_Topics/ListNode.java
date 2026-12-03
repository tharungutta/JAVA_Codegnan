package DSA_Topics;

public class ListNode {
    int val;
    ListNode next;
    
    public ListNode(int data) {
    	this.val = data;
    }
    public static void main(String[] args) {
		ListNode l1 = new ListNode(2);
		ListNode l2 = new ListNode(4);
		ListNode l3 = new ListNode(6);
		ListNode l4 = new ListNode(8);
		
		//conecting the node
		l1.next = l2;
		l2.next = l3;
		l3.next = l4;
		l4.next = null;
		
		ListNode ptr = l1;
		while(ptr != null) {
			
		}
		System.out.println(ptr.val+" ->");
        ptr = ptr.next;		
    }


}
