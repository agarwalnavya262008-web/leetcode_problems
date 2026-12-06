class Solution {
    public int[] concatWithReverse(int[] nums) {
        int n=nums.length;
        int ans[]=new int[2*n];
        for(int i=0; i<2*n; i++){
            if(i<n)
            ans[i]=nums[i];

            else
            ans[i]=nums[2*n-i-1];
        }
    
        return ans;

        
    }
    void main(){
        int nums[]={2,4,5};
       
        int ans[] = concatWithReverse(nums);
         for(int i=0; i<nums.length*2; i++)
            System.out.print(ans[i] + ",");
        
    }
}