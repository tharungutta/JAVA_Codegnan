package DSA_Topics;

public class DoublyListNode {
  int val;
  DoublyListNode next;
  DoublyListNode prev;
  
  
  public DoublyListNode() {
	  
  }
  public DoublyListNode(int val) {
	  this.val = val;
	  this.next = null;
	  this.prev = null;
  }
  
  // begining traverse
  
  public void traverseBeg(DoublyListNode node) {
	  DoublyListNode temp = node;
	  while(temp != null) {
		  System.out.println(temp.val+" ");
		  temp = temp.next;
	  }
  }
  public void traverseFromEnd(DoublyListNode node) {
	  DoublyListNode temp = node;
	  while(temp != null) {
		  System.out.println(temp.val+" ");
		  temp = temp.prev;
	  }
  }
  public static void main(String[] args) {
	DoublyListNode l1 = new DoublyListNode(2);
	DoublyListNode l2 = new DoublyListNode(5);
	DoublyListNode l3 = new DoublyListNode(6);
	
	l1.next = l2;
	l2.prev = l1;
	
	l2.next = l3;
	l3.prev = l2;
	
	DoublyListNode dd = new DoublyListNode();
	DoublyListNode hh = l1;
	dd.traverseBeg(hh);
	
	System.out.println();
	DoublyListNode ee = l3;
	dd.traverseFromEnd(ee);
}
}
