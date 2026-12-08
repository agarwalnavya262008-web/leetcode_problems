class fifteen {
    public char nextGreatestLetter(char[] letters, char target) {

        for(int i=0; i<letters.length; i++){
            if(letters[i]>target){
                return letters[i];
            }
        }
        return letters[0];
    }
    void main(){
        char [] l={'a','b','u','r'};
        char t='s';
        System.out.println(nextGreatestLetter(l,t));
    }
}