import java.util.*;

class Solution {
    public int[] solution(String[] park, String[] routes) {
        
        int sY = 0;
        int sX = 0;
        
        for (int i = 0; i < park.length; i++) {
            for (int j = 0; j < park[i].length(); j++) {
                char alp = park[i].charAt(j);
                
                if (alp == 'S') {
                    sY = i;
                    sX = j;
                    break;
                }
            }          
        }
        
        for (int i = 0; i < routes.length; i++) {
            char dir = routes[i].charAt(0);
            
            int count = Character.getNumericValue(routes[i].charAt(2));          
            
            switch (dir) {
                case 'E' :
                    if (sX + count < park[0].length()) {
                        if (check('E', sY, sX, count, park)) {
                            sX = sX + count;
                        }
                    }
                    break;
                case 'W' :
                    if (sX - count >= 0) {
                        if (check('W', sY, sX, count, park)) {
                            sX = sX - count;
                        }
                    }
                    break;
                case 'N' :
                    if (sY - count >= 0) {
                        if (check('N', sY, sX, count, park)) {
                            sY = sY - count;
                        }
                    }
                    break;
                case 'S' :
                    if (sY + count < park.length) {
                        if (check('S', sY, sX, count, park)) {
                            sY = sY + count;
                        }
                    }
                    break;
            }
            
        }
        
        int[] answer = {sY, sX};
        
        return answer;
    }
    
    public boolean check(char dir, int sY, int sX, int count, String[] park) {
        switch (dir) {
                case 'E' :
                    for (int i = sX + 1; i <= sX + count; i++) {
                        if (park[sY].charAt(i) == 'X') return false;
                    }
                    break;
                case 'W' :
                    for (int i = sX - 1; i >= sX - count; i--) {
                        if (park[sY].charAt(i) == 'X') return false;
                    }
                    break;
                case 'N' :
                    for (int i = sY - 1; i >= sY - count; i--) {
                        if (park[i].charAt(sX) == 'X') return false;
                    }
                    break;
                case 'S' :
                    for (int i = sY + 1; i <= sY + count; i++) {
                        if (park[i].charAt(sX) == 'X') return false;
                    }
                    break;
        }
        
        return true;
    }
}