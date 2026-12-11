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
            sum = 0;
            
            if (start == elements.length - 1) {
                start = 0;
                limit++;
            } else {
                start++;
            }
            
        }
        
        
        return num.size();
    }
}