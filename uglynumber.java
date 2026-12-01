class ten {
    public boolean isUgly(int n) {
        if(n<=0){
   return false;
        }
        int i=2;
        int r=0;
        while(n!=1){
            if(i>5)
                return false;
            
            r=n/i;
            
            if(n%i==0){
                n=r;

            }
            else{
                i++;
            }
        }
        return true;
    }
    void main(){
        int n=6;
        System.out.println(isUgly(n));
    }
}