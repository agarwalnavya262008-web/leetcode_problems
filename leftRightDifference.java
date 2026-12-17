class twntyfour {
    public int[] leftRightDifference(int[] nums) {
        int s=0;
       int [] ans=new int[nums.length];
        for(int i=0; i<nums.length; i++){
            int sr=0; 
            int k=i+1;
            int l=i-1;
            while(k<nums.length ){
                
                    sr=sr+nums[k];
                    k++;
            }
             int sl=0;
           while(l>=0 && l<i){
                    sl=sl+nums[l];
                    l--;
                 }
               
            s=sr-sl;
           for(int j=0; j<nums.length; j++){
            ans[i]=Math.abs(s);
           }   
            
        }
        return ans;
    }
   

}