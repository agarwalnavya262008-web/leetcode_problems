class thirteen {
    public int countDigitOccurrences(int[] nums, int digit) {
        int c=0;
       for(int i=0; i<nums.length; i++){
        int a=nums[i];
       while(a!=0){
         int dig=a%10;
        if(dig==digit){
            c++;
        }
        a=a/10;
       }
       } 
       return c;
    }
    void main(){
        int nums[]={12,34,45,22,42};
        int d=2;
        System.out.println(countDigitOccurrences(nums,d));
        
    }
}