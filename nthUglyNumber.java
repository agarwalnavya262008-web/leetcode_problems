class Solution {
    public int nthUglyNumber(int n) {
       ArrayList<Integer> l=new ArrayList<>();
       l.add(1);
       int i=0;
       int j=0;
       int k=0;
       while(l.size()<n){
        int a=l.get(i)*2;
        int b=l.get(j)*3;
        int c=l.get(k)*5;
        int m=Math.min(a,Math.min(b,c));
        l.add(m);
        if(m==a) 
        i++;
       if(m==b)
        j++;
        if(m==c)
        k++;

       }
       return l.get(n-1);
    }
    void main(){
        int n=5;
        System.out.println( nthUglyNumber(n));
    }
}