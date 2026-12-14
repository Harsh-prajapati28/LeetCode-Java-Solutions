class Solution {
    public boolean isSafe(char[][] board,int newrow,int newcol,boolean[][] visited){
        int rowsize=board.length;
        int colsize=board[0].length;
        if(newrow>=rowsize || newcol>=colsize || newrow<0 || newcol<0 || visited[newrow][newcol]==true){
            return false;
        }
        return true;
    }
    public boolean solve(char[][] board,String word,int row,int col,StringBuilder sb,boolean[][] visited){
        visited[row][col]=true;
        sb.append(board[row][col]);
          if (sb.length() == word.length()) {
            boolean found = sb.toString().equals(word);

            visited[row][col] = false;
            sb.deleteCharAt(sb.length() - 1);

            return found;
        }
        
        int newrow=row-1;
        int newcol=col;
        //up
        boolean up=false;
        if(isSafe( board, newrow, newcol,visited) && board[newrow][newcol] == word.charAt(sb.length())){
            up= solve(board,word,newrow,newcol,sb,visited);
        }
        newrow=row+1;
        newcol=col;
        //down 
        boolean down=false;
        if(isSafe( board, newrow, newcol,visited) && board[newrow][newcol] == word.charAt(sb.length())){
            down= solve(board,word,newrow,newcol,sb,visited);
        }
        newrow=row;
        newcol=col+1;
        //right
        boolean right=false;
        if(isSafe( board, newrow, newcol,visited) && board[newrow][newcol] == word.charAt(sb.length())){
           right= solve(board,word,newrow,newcol,sb,visited);
        }
        newrow=row;
        newcol=col-1;
        //left
        boolean left=false;
        if(isSafe( board, newrow, newcol,visited) && board[newrow][newcol] == word.charAt(sb.length())){
           left= solve(board,word,newrow,newcol,sb,visited);
        }
        if(up || down || right || left) {
            return true;
    }

        // Backtracking
        visited[row][col] = false;
        sb.deleteCharAt(sb.length() - 1);

        return false;
    }
    public boolean exist(char[][] board, String word) {
        int row=board.length;
        int col=board[0].length;
        boolean[][] visited=new boolean[row][col];
        for(int i = 0; i < row; i++) {
            for(int j = 0; j < col; j++) {

                if(board[i][j] == word.charAt(0)) {

                    if(solve(board, word, i, j,
                             new StringBuilder(), visited)) {
                        return true;
                    }
                }
            }
        }
       return false;
    }
}