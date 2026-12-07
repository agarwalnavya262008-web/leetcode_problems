class fouteen {
    public int isPrefixOfWord(String sentence, String searchWord) {
       String arr[]= sentence.split(" ");
       int i=0;
       while( i<arr.length){
        boolean m=true;
       if(arr[i].length()>=searchWord.length()){
        for(int j=0; j<searchWord.length(); j++){
         
               if(arr[i].charAt(j)!=searchWord.charAt(j)){
           
                m=false;
                break;
            }

          }
        
        if(m){
            return i+1;
        }
       }
       i++;
       }
       return -1;
    }
    void main(){
        String s="navys is aka navya";
        String t="navya";
        System.out.println(isPrefixOfWord(s,t));
        
    }
}