class nineteen {
    public int titleToNumber(String columnTitle) {
        int s=0;
        for(int i=0; i<columnTitle.length(); i++){
            s=s*26+(columnTitle.charAt(i)-'A' +1);

        }
        return s;
    }
    void main(){
        String s="AA";
        System.out.println(titleToNumber    (s));
        
    }
}