class eleven {
    public boolean isMonotonic(int[] nums) {
    
        int n=nums.length;
        int i=0;
        int j=1;
        while(j<n && nums[i]==nums[j]){
            i++;
            j++;
        }
        if(j==n){
            return true;
        }
        if(nums[i]<=nums[j]){
       while(  j<n && nums[i]<=nums[j]){
        
            i++;
            j++;
        
    }
        }
        else{
        while(  j<n && nums[i]>=nums[j] ){
        
            i++;
            j++;
    
       

        }
        }
    
     
    if(j<n){
        return false;
    }
    return true;
    

    }
    void main(){
        int arr[]={2,5,6,7,8};
        System.out.println(isMonotonic(arr));
    }
}