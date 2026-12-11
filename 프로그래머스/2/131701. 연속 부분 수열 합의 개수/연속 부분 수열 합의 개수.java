import java.util.*;

class Solution {
    public int solution(int[] elements) {
        Set<Integer> num = new HashSet<>();
        
        int sum = 0;
        int start = 0;
        int limit = 1;
        
        while (limit <= elements.length) {
            for (int i = start; i < start + limit; i++) {
                    sum += elements[i % elements.length];
            }
            
            num.add(sum);
            
            while (start <= elements.length-1) {
                sum -= elements[start % elements.length];
                start++;
                sum += elements[(start + limit - 1) % elements.length];
                num.add(sum);
            }
            
            sum = 0;
            start = 0;
            limit++;
            
        }
        
        
        return num.size();
    }
}