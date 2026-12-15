import java.util.*;

class Solution {
    public long solution(int[] sequence) {
        long answer = 0;
        
        int[] perse1 = new int[sequence.length];
        int[] perse2 = new int[sequence.length];
        
        for (int i = 0; i < sequence.length; i++) {
            if (i % 2 == 0) {
                perse1[i] = -sequence[i];
            } else {
                perse1[i] = sequence[i];
            }
        }
        
        for (int i = 0; i < sequence.length; i++) {
            if (i % 2 == 0) {
                perse2[i] = sequence[i];
            } else {
                perse2[i] = -sequence[i];
            }
        }
        
        long[] dp1 = new long[sequence.length];
        long[] dp2 = new long[sequence.length];
        
        dp1[0] = perse1[0];
        dp2[0] = perse2[0];
        
        answer = Math.max(dp1[0], dp2[0]);
        
        for (int i = 1; i < sequence.length; i++) {
            dp1[i] = Math.max(dp1[i-1] + perse1[i], perse1[i]);
            
            dp2[i] = Math.max(dp2[i-1] + perse2[i], perse2[i]);
            
            answer = Math.max(answer, dp1[i]);
            
            answer = Math.max(answer, dp2[i]);
            
        }
        
        return answer;
    }
}