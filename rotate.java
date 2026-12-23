import java.*;
class Solution {
    public void rotate(int[] nums, int k) {
        Queue<Integer> q=new LinkedList<>();
        for(int i=0; i<nums.length; i++){
            q.add(nums[i]);

        }
        k=k%nums.length;
        int c=0;
        while(c< nums.length-k){
            q.offer(q.poll());
            c++;

        }
        Integer arr[]=q.toArray(new Integer[0]);
        for(int i=0; i<nums.length; i++){
            nums[i]=arr[i];
        }
        return;

    }
}