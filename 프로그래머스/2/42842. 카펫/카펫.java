import java.util.*;

class Solution {
    public int[] solution(int brown, int yellow) {
        int[] answer = {};
        
        answer = new int[2];
        
        int w = 0;
        int h = 0;
        int max = 0;
        
        for (int i = 1; i * i <= yellow; i++) {
            if (yellow % i == 0) {
                w = yellow / i;
                h = i;
                
                max = 2 * (w + 2) + 2 * h;
                
                System.out.println("가로 길이 : " + w);
                System.out.println("세로 길이 : " + h);
                System.out.println("넓이 : " + max);
                
                if (max == brown) {
                    answer[0] = w + 2;
                    answer[1] = h + 2;
                    break;
                }
                
            }
        }
        
        return answer;
    }
}