import java.util.*;

class Solution {
    public int solution(int[][] sizes) {
        int answer = 0;
        int[] max = new int[sizes.length];
        int[] min = new int[sizes.length];
        
        for (int i = 0; i < sizes.length; i++) {
            int m = 0;
            int n = 0;
            for (int j = 0; j < sizes[i].length; j++) {
                int num = sizes[i][j];
                if (num > m) {
                    n = m;
                    m = num;
                } else {
                    n = num;
                }
            }
            
            max[i] = m;
            min[i] = n;
        }
        
        Arrays.sort(max);
        Arrays.sort(min);
        
        answer = max[sizes.length - 1] * min[sizes.length - 1];
        
        return answer;
    }
}