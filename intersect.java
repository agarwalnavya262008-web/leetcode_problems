class twentysix {
    public int[] intersect(int[] nums1, int[] nums2) {
        int n=nums1.length;
        int m=nums2.length;
        int arr[]=new int[Math.min(n,m)];
        boolean used[]=new boolean[m];
        int k=0;
       for(int i=0; i<n; i++ ){
            for(int j=0; j<m; j++){
                if(nums1[i]==nums2[j] && !used[j]){
                    arr[k]=nums1[i];
                    k++;
                    used[j]=true;
                    break;
                } }
              }
        return Arrays.copyOf(arr,k);
    }
}