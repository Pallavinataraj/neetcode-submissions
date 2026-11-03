class Solution {
    public boolean isValidSudoku(char[][] board) {
        Set<String> seen=new HashSet<>();
        for(int i=0;i<board.length;i++){
            for(int j=0;j<board[0].length;j++){
                char current=board[i][j];
                if(current=='.'){
                    continue;
                }
                String row = current + "in row" + i;
                String col = current + "in col" + j;
                String box = current + "in box" + (i/3) + "-" + (j/3);
                if(!seen.add(row) || !seen.add(col) || !seen.add(box)){
                    return false;
                }
            }
        }
        return true;
    }
}
