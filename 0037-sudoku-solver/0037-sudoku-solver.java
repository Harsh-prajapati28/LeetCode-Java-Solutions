class Solution {
    static boolean isSafe(char[][] board,char currValue,int row,int col){
        //check row
        for(int i=0;i<9;i++){
            if(board[row][i]==currValue){
                return false;
            }
        }
        //check col
        for(int i=0;i<9;i++){
            if(board[i][col]==currValue){
               return false;
            }
        }
        //check square
        int startRow=row-row%3;
        int startCol=col-col%3;
        for(int i=startRow;i<=startRow+2;i++){
            for(int j=startCol;j<=startCol+2;j++){
                if(board[i][j]==currValue){
                    return false;
                }
            }
        }
        return true;
    }
    static boolean findEmptyCell(char[][] board,int[] emptyCell){
        for(int i=0;i<9;i++){
            for(int j=0;j<9;j++){
                if(board[i][j]=='.'){
                    emptyCell[0]=i;
                    emptyCell[1]=j;
                    return true;
                }
            }
        }
        return false;
    }
    static boolean solveSudokuHelper(char[][] board){
        int[]emptyCell=new int[2];
        if(!findEmptyCell(board,emptyCell)){
            return true;
        }
        int row=emptyCell[0];
        int col=emptyCell[1];
        for(int i=1;i<=9;i++){
            char currValue=(char) (i+'0');
            if(isSafe(board,currValue,row,col)){
               board[row][col]=currValue;
               if( solveSudokuHelper(board)){
                     return true;
               }
               board[row][col]='.';
            }
            
          
        }
        return false;
    }
    public void solveSudoku(char[][] board) {
        solveSudokuHelper(board);
    }
}