class Solution {
    public boolean exist(char[][] board, String word) {
        int rows = board.length;
        int cols = board[0].length;
        for(int i=0;i<rows;i++){
            for(int j=0;j<cols;j++){
                boolean b=search(i,j,0,board,word);
                if(b)return b;
            }
        }
        return false;
    }
    boolean search(int row,int col,int word_index,char[][] board,String word){
        if(word_index==word.length()){
            return true;
        }
        int rows = board.length;
        int cols = board[0].length;
        if(row<0||row==rows||col<0||col==cols){
            return false;
        }
        if(board[row][col]!=word.charAt(word_index))return false;
        
        char temp=board[row][col];
        board[row][col]='*';
        boolean result=search(row+1,col,word_index+1,board,word)||
                        search(row,col+1,word_index+1,board,word)||
                        search(row-1,col,word_index+1,board,word)||
                        search(row,col-1,word_index+1,board,word);
        board[row][col]=temp;
        return result;
    }
}