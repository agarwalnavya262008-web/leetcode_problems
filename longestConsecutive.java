import java.util.*;
class twentytwo {
    public int longestConsecutive(int[] nums) {
        if(nums.length==0){
            return 0;
        }
        Arrays.sort(nums);
        HashSet<Integer> h=new HashSet<>();
        for(int i=0; i<nums.length; i++){
            h.add(nums[i]);
        }
        int max=0;
        for(int num: h){
        if(!h.contains(num-1)){
            int c=1;
            int curr=num;
            while(h.contains(curr+1)){
                c++;
                curr++;
            }
            max=Math.max(max,c);
        }
        }
        return max;
    }
    void main(){
        int []n={1,4,6,8,3};
        System.out.println(longestConsecutive(n));
        
    }
}