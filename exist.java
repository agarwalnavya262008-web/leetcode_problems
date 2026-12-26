
class thirtythree {
    public boolean exist(char[][] board, String word) {
       int n=board.length;
       int m=board[0].length;
       for(int i=0; i<n; i++){
        for(int j=0; j<m; j++){
            if(search(board,word,i,j,0)){
                return true;
            }
        }
       } 
       return false;
    }
    public boolean search(char[][] b,String s,int r,int c,int index){
         int n=b.length;
       int m=b[0].length;
        if(r<0 || c<0 || r>=n || c>=m){
            return false;
        }
        if(b[r][c] !=s.charAt(index)){
            return false;
        }
        if(index==s.length()-1){
            return true;
        }
        char t=b[r][c];
        b[r][c]='*';
       boolean found= search(b,s,r+1,c,index+1)||
        search(b,s,r-1,c,index+1)||
        search(b,s,r,c+1,index+1)||
        search(b,s,r,c-1,index+1);

        b[r][c]=t;
        return found;
    }
}