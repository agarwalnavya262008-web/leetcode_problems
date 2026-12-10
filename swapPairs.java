/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
import java.util.*
class Solution {
    public ListNode swapPairs(ListNode head) {
       
        if(head== null || head.next==null){
            return head;
        }
         ListNode curr= head;
        ListNode prev=null;
          ListNode Next=curr.next;
        while(  curr!=null && Next != null){
           ListNode after=Next.next;
            Next.next=curr;
            curr.next=after;
            if(prev != null){
                prev.next=Next;
            }
            else{
                head=Next;
            }
            //update
            prev=curr;
            curr=after;
            if(after!= null){
            Next=after.next;

            }
            else{
                Next=null;
            }
             }
        return head;
    }
    void main(){
        
    }
}