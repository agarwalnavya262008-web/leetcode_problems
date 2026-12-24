
 
  static class ListNode {
     int val;
     ListNode next;
     ListNode() {}
     ListNode(int val) { this.val = val; }
   ListNode(int val, ListNode next) { this.val = val; this.next = next; }
  }
 
class thirty {
    public void reorderList(ListNode head) {
        if(head==null || head.next==null)
        return;
        ListNode m=head;
        ListNode slow=head;
        ListNode fast=head;
        while(fast.next!=null && fast.next.next!=null){
            slow=slow.next;
            fast=fast.next.next;
        }
        ListNode m1=head;
        ListNode m2=slow.next;
        slow.next=null;

        ListNode prev=null;
        ListNode curr=m2;
        while(curr!=null){
            ListNode next=curr.next;
            curr.next=prev;
         prev=curr;
        curr=next;

        }
        m2=prev;
        while(m2!=null){
            ListNode t1=m1.next;
            ListNode t2=m2.next;
            m1.next=m2;
            m2.next=t1;
            m1=t1;
            m2=t2;
        }

    }
}