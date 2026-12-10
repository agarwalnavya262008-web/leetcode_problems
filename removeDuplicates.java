class seventeen{
 public int removeDuplicates(int[] nums) {
        int k=nums.length;
        int i=0;
        for(int j=i+1; j<k; j++){
            if(nums[i] != nums[j]){
                 i++;
                nums[i]=nums[j];  }  }  
        System.out.println(nums); 
        return i+1;

    }
    
    void main(){
        int arr[]={2,4,5,6,6,6};
        System.out.println(removeDuplicates(arr));
        
    }
}