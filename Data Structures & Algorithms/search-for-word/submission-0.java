class Solution {
    private static boolean dfs(int i,int j,int pos,char[][] board,String word){
        if(pos==word.length()){
            return true;
        }
        if(i<0 || j<0 || i>=board.length || j>=board[0].length
        || board[i][j]!=word.charAt(pos)){
                return false;
        }
        char temp=word.charAt(pos);
        board[i][j]='#';
        boolean found=dfs(i+1,j,pos+1,board,word)
        ||dfs(i-1,j,pos+1,board,word) || dfs(i,j-1,pos+1,board,word)
        ||dfs(i,j+1,pos+1,board,word);
        board[i][j]=temp;
        return found;
    }
    public boolean exist(char[][] board, String word) {
        int m=board.length;
        int n=board[0].length;
        int len=word.length();
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(board[i][j]==word.charAt(0)){
                    if(dfs(i,j,0,board,word)){
                        return true;
                    }
                }
                
            }
        }
        return false;
    }
}
