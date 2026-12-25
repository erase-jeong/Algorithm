import java.util.*;

class Solution {
    public int[] solution(String[] park, String[] routes) {
        int[] answer = {};
        
        //1.공원을 만든다
        char[][] map=new char[park.length][park[0].length()];
        int[] pos=new int[2];
        
        for(int i=0;i<park.length;i++){
            String line=park[i];
            for(int j=0;j<line.length();j++){
                map[i][j]=line.charAt(j);
                if(map[i][j]=='S'){
                    pos[0]=i;
                    pos[1]=j;
                }
            }
        }
        //공원 확인
        System.out.println("--- 공원 확인 ---");
        for(char[] row : map){
            System.out.println(Arrays.toString(row));
        }
        System.out.println("start : "+Arrays.toString(pos));
        
        //2.route를 순회를 한다.
        //여기서 임시로 값을 받는 nr,nc를 쓴다. -=> 그리고 갱신
        for(int i=0;i<routes.length;i++){
            String[] route=routes[i].split(" ");
            int nr=pos[0];
            int nc=pos[1];
            int distance=Integer.parseInt(route[1]);
            boolean canMove=true;
            
            //현재 명령어 확인
            System.out.println("\n==== "+routes[i]+" =====");
            System.out.println("이동 전 위치 : "+Arrays.toString(pos));
            
            //3. 이동거리만큼 한 칸씩 이동한다.
            for(int j=0;j<distance;j++){
                if(route[0].equals("N")){
                    nr--;
                }else if(route[0].equals("S")){
                    nr++;
                }else if(route[0].equals("W")){
                    nc--;
                }else if(route[0].equals("E")){
                    nc++;
                }
                
                //이동한 임시 좌표 확인
                System.out.println((j+1)+"칸 이동 -> "+nr+", "+nc);
                
                //4.공원 범위를 벗어나는지 검사한다. 
                if(nr<0 || nr>map.length-1 || nc<0 || nc>map[0].length-1){
                    System.out.println("범위 벗어남!");
                    canMove=false;
                    continue;   
                }
                
                // ★ 실제 검사하는 좌표 확인
                System.out.println("검사할 좌표 : " + i + ", " + j);
                System.out.println("이동한 좌표 : " + nr + ", " + nc);
                
                //5.장애물이 있는지 검사한다.
                if(map[nr][nc]=='X'){
                    System.out.println("장애물 발견!");
                    canMove=false;
                    continue;  
                } 
            }
            // ★ 이동 가능 여부 확인
            System.out.println("canMove : " + canMove);
                
            //모든 이동이 끝나면 실제 위치 갱신
            if(canMove){
                pos[0]=nr;
                pos[1]=nc;
            }
            
            // ★ 명령어 수행 후 실제 위치 확인
            System.out.println("최종 위치 : " + Arrays.toString(pos));
        }
        
        return pos;
    }
}