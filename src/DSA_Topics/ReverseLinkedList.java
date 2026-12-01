package DSA_Topics;

public class ReverseLinkedList {
  public ListNode reverseWithSp(ListNode head) {
	  if(head == null) {
		  return null;
	  }
	  if(head.next == null) {
		  return head;
	  }
	  
	  ListNode preNode = null;
	  ListNode curnode = head;
	  
	  while(curnode != null) {
		  ListNode nextnode = curnode.next;
		  curnode.next = preNode;
		  preNode = curnode;
		  curnode = nextnode;
	  }
	  head = preNode;
	  return head;
  }
  public void traverse(ListNode head) {
	  ListNode ptr = head;
	  while(ptr != null) {
		  System.out.println(ptr.val+"->");
		  ptr = ptr.next;
	  }
  }
  public static void main(String[] args) {
	ListNode l1 = new ListNode(3);
	ListNode l2 = new ListNode(8);
	ListNode l3 = new ListNode(1);
	ListNode l4 = new ListNode(7);
	
	// Link the nodes 
	l1.next = l2;
	l2.next = l3;
	l3.next = l4;
	l4.next = null;
	
	ReverseLinkedList rr= new ReverseLinkedList();
	ListNode head = l1;
	rr.traverse(head);
	
	System.out.println();
	head = rr.reverseWithSp(head);
	System.out.println("---------- Reverse------------");
	rr.traverse(head);
}
}
