import java.util.*;

class Solution {
    public long solution(int[] sequence) {
        long answer = 0;
        
        int value = 0;
        
        long dp1 = sequence[0];
        long dp2 = -sequence[0];      
        
        answer = Math.max(dp1, dp2);
        
        for (int i = 1; i < sequence.length; i++) {
            
            if (i % 2 == 0) {
                value = sequence[i];
            } else {
                value = -sequence[i];
            }
            
            dp1 = Math.max(dp1 + value, value);
            
            dp2 = Math.max(dp2 + (-value), (-value));
            
            answer = Math.max(answer, dp1);
            
            answer = Math.max(answer, dp2);
            
        }
        
        return answer;
    }
}