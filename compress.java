class twntythree {
    public int compress(char[] chars) {
        String s="";
            for(int j=0; j<chars.length; j++){
            int c=0;
            
            char ch =chars[j];
    while(j<chars.length && chars[j]==ch){
                 c++;
                 j++;
                  
            }
            j--;
            s+=ch;
            if(c>1){
                s +=c;
            }
        
                } 
    char arr[]=s.toCharArray();
    for(int i=0; i<arr.length; i++){
        chars[i]=arr[i];
    }
    return arr.length; 
       }
       void main(){
        char []c={'a','a','b','b','b'};
        System.out.println(compress(c));
       }

}