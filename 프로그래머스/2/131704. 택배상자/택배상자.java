import java.util.*;

class Solution {
    public int solution(int[] order) {
        int answer = 0;
        
        Stack<Integer> con = new Stack<>();
        
        Stack<Integer> bojo = new Stack<>();
        
        for (int i = order.length; i > 0; i--) {
            con.push(i);
        }
        
        for (int i = 0; i < order.length; i++) {
            int num = order[i];
            
            while (!con.isEmpty() && num >= con.peek()) {
                int n = con.pop();
                bojo.push(n);
            }
            
            if (!con.isEmpty() && num == con.peek()) {
                answer++;
                con.pop();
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