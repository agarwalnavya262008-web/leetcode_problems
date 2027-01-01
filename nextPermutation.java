import java.util.*;
class forty {
    public void nextPermutation(int[] nums) {
        int n=nums.length;
        int c=0;
        for(int i=n-1; i>0; i--){

                if(nums[i] > nums[i-1]){
                    c++;
                

                    int j=n-1;
                    while(nums[j] <= nums[i-1]){
                        j--;
                    }
                        int l=nums[i-1];
                        nums[i-1]=nums[j];
                        nums[j]=l;
                        Arrays.sort(nums,i,n);
                        return;
        }
    }
        
                        if(c==0){
                  Arrays.sort(nums);
                            return ;
                        }               
        
        return;
        
    }
}