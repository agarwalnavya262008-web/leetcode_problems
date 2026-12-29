import java.util.*;
class thirtyseven {
    public boolean canConstruct(String ransomNote, String magazine) {
        HashMap<Character,Integer> h=new HashMap<>();
        for(int i=0; i<magazine.length(); i++){
            char ch=magazine.charAt(i);
            h.put(ch,h.getOrDefault(ch,0)+1);
        }
        for(int i=0; i<ransomNote.length(); i++){
            char c=ransomNote.charAt(i);
            if(h.containsKey(c)&& h.get(c)>0){
             h.put(c,h.get(c)-1);
            }
            else
            return false;
        }
        return true;
        
    }
}