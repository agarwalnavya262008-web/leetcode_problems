class twentyfive {
    public int minElement(int[] nums) {
        int m= Integer.MAX_VALUE;
        for(int i=0; i<nums.length; i++){
           int s=0;
         int x=nums[i];
            while(x!=0){
            int  r=x%10;
                s=s+r;
                x=x/10;
            }
        m= Math.min(s,m);
        }
        return m;
      
    }
}