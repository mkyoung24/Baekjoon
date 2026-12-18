import java.util.*;

class Solution {
    public int solution(int[] order) {
        int answer = 0;
        
        int current = 1;
        
        Deque<Integer> bojo = new ArrayDeque<>();
        
        for (int i = 0; i < order.length; i++) {
            int num = order[i];
            
            while (num > current) {
                bojo.push(current);
                current++;
            }
            
            if (num == current) {
                current++;
                answer++;
            } else if (!bojo.isEmpty() && num == bojo.peek()) {
                answer++;
                bojo.pop();
            } else {
                return answer;
            }
            
        }
        
        return answer;
    }
}