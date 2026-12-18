class twntyfive {
    public String reverseWords(String s) {
      StringBuilder str=new StringBuilder();
        String a[]=s.trim().split("\\s+");
        int n=a.length;
        for(int i=n-1; i>=0; i--){
           if(i== 0){
            str.append(a[i] );

           }
           else{
            str.append(a[i]+ " ");
           }
        }

       // String ans= Arrays.toString(a);
      return str.toString();
        
    }
}