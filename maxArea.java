class Sixteen {
    public int maxArea(int[] height) {
        int n=height.length;
        int area=0;
        int i=0;
        int j=n-1;
      while( i<n && j>0){
        
     
       int  newarea=Math.min(height[i],height[j])*(j-i);
      if(area<newarea){
        area=newarea;
       }
        if(height[i] <height[j]){
            i++;
        }
        else{
            j--;
        }
    
    }
    return area;
}
void main(){
    int [] h={1,1};
    System.out.println(maxArea(h));
}
    }