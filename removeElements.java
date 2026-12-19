class twentyfive {
    public ListNode removeElements(ListNode head, int val) {
       
        if(head==null ){
            return null;
        }
        // if(head.val==val){
          //  return head.next;
       // }
       if(head.val==val){
        head=head.next;
       }
       while(head != null && head.val==val){
        head=head.next;
       }
        ListNode prev=head;
        ListNode curr=(head == null)? null :head.next;
    
        
        while(curr !=null){
            if(curr.val==val){
                prev.next=curr.next;
                  }
            else{
                prev=curr;
            }
            curr=curr.next;
        }
    return head;
        
    }
}