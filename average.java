class twenty {
    public double average(int[] salary) {
        int max=salary[0];
        int min=salary[0];
        int n=salary.length;
               for(int i=0; i<n; i++){
            if(salary[i]>max){
                max=salary[i];
            }
            if(salary[i]<min){
                min=salary[i];
            }
        }
        double s=0;
        for(int i=0; i<n; i++){
            if(salary[i] !=max && salary[i] !=min){
                s=s+salary[i];
            }
        }
        return s/(n-2);
    }
    void main(){
        int s[]={5000,4000,3000,2000,1000};
        System.out.println(average(s));
        
    }
}