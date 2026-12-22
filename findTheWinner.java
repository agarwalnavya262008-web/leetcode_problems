import java.util.*;
class twntyeight {
    public int findTheWinner(int n, int k) {
        Queue<Integer> q=new LinkedList<>();
        for(int i=1; i<n+1; i++){
            q.offer(i);
        }
        while(q.size()>1){
        int c=1;
        while(c<k){
            q.offer(q.poll());
            c++;
        }
         q.poll();
        }
       
        return q.peek();
    }
}