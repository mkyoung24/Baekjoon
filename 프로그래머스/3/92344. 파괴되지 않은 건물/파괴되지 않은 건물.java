class Solution {
    public int solution(int[][] board, int[][] skill) {
        int answer = 0;
        
        int y = board.length;
        int x = board[0].length;
        
        int[][] map = new int[y+1][x+1];
        
        for (int i = 0; i < skill.length; i++) {
            
            int type = skill[i][0];
            int r1 = skill[i][1];
            int c1 = skill[i][2];
            int r2 = skill[i][3];
            int c2 = skill[i][4];
            int degree = skill[i][5];
            
            if (type == 1) {
                degree = -degree;
            }
            
            map[r1][c1] += degree;
            map[r2+1][c1] -= degree;
            map[r1][c2+1] -= degree;
            map[r2+1][c2+1] += degree; 
            
        }
        
        for (int i = 0; i < y; i++) {
            for (int j = 1; j < x; j++) {
                map[i][j] += map[i][j-1];
            }
        }
        
        for (int i = 1; i < y; i++) {
            for (int j = 0; j < x; j++) {
                map[i][j] += map[i-1][j];
            }
        }
        
        for (int i = 0; i < y; i++) {
            for (int j = 0; j < x; j++) {
                board[i][j] += map[i][j];
                
                if (board[i][j] > 0) answer++;
                    
            }
        }
        
        return answer;
    }
}