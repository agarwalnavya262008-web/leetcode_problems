class twelve{
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        int k=0; int i=0; int j=0;
        int m=nums1.length;
        int n=nums2.length;
      int []  nums3=new int[m+n];
      int l=0;
        while(i<m &&j<n){
                if(nums1[i] <= nums2[j] ){
                    nums3[k++]=nums1[i++];  }
                else 
                nums3[k++]=nums2[j++]; }
    if(i==m){
            for(j=j; j<n; j++){
                nums3[k++]=nums2[j];  } }
        if(j==n){
            for(i=i; i<m; i++){
                nums3[k++]=nums1[i];  }  }
    
            if(k%2 != 0){
             l=k/2;
          return nums3[l];
            }
          else{
              return (nums3[k/2] + nums3[(k-1)/2])/2.0;
          }
             
    }
    void main(){
        int n1[]={1,3};
        int n2[]={2};
        System.out.println(findMedianSortedArrays(n1,n2));
        
    }
}