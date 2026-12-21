class twentyseven {
    static class ListNode {
    int val;
      ListNode next;
    ListNode() {}
      ListNode(int val) { this.val = val; }
     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
  }
    public ListNode oddEvenList(ListNode head) {
        if(head == null || head.next==null)
        return head;
        ListNode o=head;
        ListNode e=head.next;
        ListNode ne=head.next;
        while(o !=null && o.next!=null && e!=null && e.next!=null){
            o.next=o.next.next;
            e.next=e.next.next;
            o=o.next;
            e=e.next;
        }
        o.next=ne;
      
        return head;
    }
}