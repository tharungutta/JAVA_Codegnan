package DSA_Topics;

public class DeleteCase {
	
	//delete at begining
  public ListNode deleteAtBeg(ListNode head) {
	  head = head.next;
	  return head;
  }
  
  // delete at any pos
  public ListNode deleteAtAnyPos(ListNode head, int pos) { 
	  ListNode ptr = head;
	  for(int i=1; i<pos-1;i++) {
		  ptr = ptr.next;
	  }
	  ListNode nodeToBeDelete = ptr.next;
	  ListNode nextNode = nodeToBeDelete.next;
	  ptr.next = nextNode;
	  return head;
  }
  //delete at end
  public ListNode deleteAtEnd(ListNode head) {
	  ListNode ptr = head;
	  // traverse prev node of deleted node
	  while(ptr.next.next!= null) {
		  ptr = ptr.next;
	  }
	  ptr.next = null;
	  return head;
  }
  //traverse it
  public void traverse(ListNode head) {
	  ListNode ptr = head;
	  while(ptr != null) {
		  System.out.print(ptr.val+"->");
		  ptr = ptr.next;
	  }
  }
  public static void main(String[] args) {
	// create the nodes
	  
	  ListNode l1 = new ListNode(3);
	  ListNode l2 = new ListNode(8);
	  ListNode l3 = new ListNode(1);
	  ListNode l4 = new ListNode(7);
	  ListNode l5 = new ListNode(2);
	  ListNode l6 = new ListNode(9);
	  
	  // link the nodes
	  l1.next = l2;
	  l2.next = l3;
	  l3.next = l4;
	  l4.next = l5;
	  l5.next = l6;
	  l6.next = null;
	  
	  DeleteCase dc = new DeleteCase();
	  ListNode head = l1;
	  System.out.println("before deleting");
	  dc.traverse(head);
	  
	  System.out.println();
	  head = dc.deleteAtBeg(head);
	  System.out.println("----delete at begining---------");
	  dc.traverse(head);
	  
	  System.out.println();
	  head = dc.deleteAtAnyPos(head, 3);
	  System.out.println("----delete at position 3----");
	  dc.traverse(head);

	  System.out.println();
	  head = dc.deleteAtEnd(head);
	  System.out.println("----delete at end----");
	  dc.traverse(head);
	  
}
}
