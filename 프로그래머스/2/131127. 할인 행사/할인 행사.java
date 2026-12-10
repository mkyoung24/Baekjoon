import java.util.*;

class Solution {
    public int solution(String[] want, int[] number, String[] discount) {
        int answer = 0;
        
        Map<String, Integer> mart = new HashMap<>();
        
        for (int i = 0; i < want.length; i++) {
            mart.put(want[i], number[i]);
        }
        
        Map<String, Integer> cart = new HashMap<>();
        
        for (int i = 0; i < 10; i++) {
            cart.put(discount[i], cart.getOrDefault(discount[i], 0) + 1);
        }
        
        if (mart.equals(cart)) answer++;
        
            
        int start = 0;
        int end = 9;
        
        while (end + 1 < discount.length) {
            cart.put(discount[start], cart.getOrDefault(discount[start], 0) - 1);
            
            if (cart.get(discount[start]) == 0) cart.remove(discount[start]);
            
            start++;
            end++;
            
            cart.put(discount[end], cart.getOrDefault(discount[end], 0) + 1);
            
            if (mart.equals(cart)) answer++;
            
        }
        
        return answer;
    }
}