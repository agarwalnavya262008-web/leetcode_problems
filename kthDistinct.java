import java.util.*;
class thirtyeight {
    public String kthDistinct(String[] arr, int k) {
       ArrayList<String> list=new ArrayList<>();
        HashMap<String,Integer> h=new HashMap<>();
        for(int i=0; i<arr.length; i++){
            h.put(arr[i],h.getOrDefault(arr[i],0)+1);

        }
        for(int i=0; i<arr.length; i++){
            if(h.get(arr[i])==1){
                list.add(arr[i]);
            }
        }
        
            if(k<=list.size())
            return list.get(k-1);
        else
        return "";
    }
}