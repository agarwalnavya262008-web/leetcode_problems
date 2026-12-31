class thirtynine {
    public boolean canJump(int[] nums) {
         int maxr=0;
         int n=nums.length;
        for(int i=0; i<n; i++){
            if(i>maxr)
            return false;
            maxr=Math.max(maxr,i+nums[i]);
            if(maxr>=n-1){
                return true;
            }
        
    }
    return true;
    
    }
}