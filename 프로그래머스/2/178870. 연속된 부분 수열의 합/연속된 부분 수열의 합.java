import java.util.*;

class Solution {
    public int[] solution(int[] sequence, int k) {
        int start = 0;
        int end = 0;
        int num = sequence[0];
        
        int cnt = 1000000;
        int s = 1000000;
        int e = 0;
        
        while (start <= end && end < sequence.length) {
            if (num < k) {
                
                if (end + 1 >= sequence.length) break;
                
                end++;
                num += sequence[end];

            } else {
                if (num == k) {
                    if (cnt > end - start) {
                        cnt = end - start;
                        s = start;
                        e = end;
                    } else if (cnt == end - start) {
                        if (s > start) {
                            s = start;
                            e = end;
                        }
                    }
                }
                
                num -= sequence[start];
                start++;
            }
        }
        
        int[] answer = {s, e};
        
        return answer;
        
    }
}