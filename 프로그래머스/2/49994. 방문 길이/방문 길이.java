import java.util.*;

class Solution {
    public int solution(String dirs) {
        int[] pos=new int[2];
        int[][] dot=new int[11][11];
        boolean [][][][] line=new boolean[11][11][11][11];
        pos[0]=5;
        pos[1]=5;
        int answer = 0;
        
        Map<String, int[]> map=new HashMap<>();
        map.put("U", new int[]{-1, 0});
        map.put("D", new int[]{1, 0});
        map.put("R", new int[]{0, 1});
        map.put("L", new int[]{0, -1});
        
        for(int i=0;i<dirs.length();i++){
            int nr=pos[0];
            int nc=pos[1];
            
            //점 이동
            int[] p=map.get(String.valueOf(dirs.charAt(i))); 
            nr+=p[0];
            nc+=p[1];
            
            //점 이동 가능한지 파악하기
            if(nr<0 || nr>=11 || nc<0 || nc>=11){  
                continue;
            }
            
            //선 방문여부 체크
            if(!line[pos[0]][pos[1]][nr][nc]){
                line[pos[0]][pos[1]][nr][nc]=true;
                line[nr][nc][pos[0]][pos[1]]=true;
                answer++;
            }
            
            //선에 이미 방문했더라도 위치는 갱신되어야 한다.
            pos[0]=nr;
            pos[1]=nc;
           
        }
        
        return answer;
    }
}