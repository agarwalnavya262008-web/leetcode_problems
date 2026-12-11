class eighteen {
    public int strStr(String haystack, String needle) {
        int n=haystack.length();
        

        for(int i=0; i<n; i++){
            if(i+needle.length()<=n){
             if( needle.equals(haystack.substring(i,i+needle.length())) ){ 
                 return i; 
             }
                
            }
            
                
            
        }
        return -1;
        
    }
    void main(){
        String h="leetcode";
        String q="leeto";
        System.out.println(strStr(h,q));
        
    }
}