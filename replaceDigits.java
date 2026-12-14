class twentyone {
    public String replaceDigits(String s) {
        StringBuilder sb=new StringBuilder(s);
        for(int i=0; i<s.length(); i++){
            if(s.charAt(i)>122 || s.charAt(i)<97){
              char ch=(char)(s.charAt(i-1)+(s.charAt(i)-'0'));
              sb.setCharAt(i,ch);
            }
        }
        return sb.toString();

    }
    void main(){
      String s="ab1de2h4";
      System.out.println(replaceDigits(s));
      
    }
}