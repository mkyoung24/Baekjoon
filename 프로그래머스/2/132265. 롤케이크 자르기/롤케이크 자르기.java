import java.util.*;

class Solution {
    public int solution(int[] topping) {
        int answer = 0;
        
        Map<Integer, Integer> ch = new HashMap<>();
        Map<Integer, Integer> br = new HashMap<>();
        
        int start = 0;
        
        ch.put(topping[0], ch.getOrDefault(topping[0], 0) + 1);
        
        for (int i = 1; i < topping.length; i++) {
            br.put(topping[i], br.getOrDefault(topping[i], 0) + 1);
        }
        
        while (start < topping.length-1) {
            start++;
            
            ch.put(topping[start], ch.getOrDefault(topping[start], 0) + 1);
                
            br.put(topping[start], br.get(topping[start]) - 1);
            
            if (br.get(topping[start]) == 0) {
                br.remove(topping[start]);
            }
            
            if (ch.size() == br.size()) answer++;
         }
        
        return answer;
    }
}