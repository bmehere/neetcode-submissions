class Solution {
    public boolean isValidSudoku(char[][] board) {

        Set<Character>[] rows = new HashSet[9];
        Set<Character>[] cols = new HashSet[9];
        Set<Character>[] box = new HashSet[9];

        for(int i=0; i<9; i++){
            rows[i] = new HashSet<>();
            cols[i] = new HashSet<>();
            box[i] = new HashSet<>();
        }

        for (int r = 0; r < 9; r++) {
            for (int c = 0; c < 9; c++) {

                char ch = board[r][c];

                if(ch == '.'){
                    continue;
                }

                int boxIndex = (r/3) * 3 + (c/3);

                if(rows[r].contains(ch) || cols[c].contains(ch) || box[boxIndex].contains(ch)){
                    return false;
                }

                rows[r].add(ch);
                cols[c].add(ch);
                box[boxIndex].add(ch);




            }

        }
        return true;
    }
}
