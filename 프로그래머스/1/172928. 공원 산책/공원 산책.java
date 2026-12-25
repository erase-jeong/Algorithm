class Solution {
    public int[] solution(String[] park, String[] routes) {

        char[][] map = new char[park.length][park[0].length()];
        int[] start = new int[2];

        // 1. 공원 지도 생성 및 시작 위치 탐색
        for(int i = 0; i < park.length; i++){
            String line = park[i];

            for(int j = 0; j < line.length(); j++){
                map[i][j] = line.charAt(j);

                if(map[i][j] == 'S'){
                    start[0] = i;
                    start[1] = j;
                }
            }
        }

        // 2. 이동 명령어를 하나씩 처리
        for(int i = 0; i < routes.length; i++){
            String[] dirs = routes[i].split(" ");

            int nr = start[0]; // 임시 행
            int nc = start[1]; // 임시 열
            int distance = Integer.parseInt(dirs[1]);

            boolean canMove = true;

            // 3. 이동 거리만큼 한 칸씩 이동
            for(int j = 0; j < distance; j++){

                if(dirs[0].equals("N")){
                    nr--;
                }else if(dirs[0].equals("S")){
                    nr++;
                }else if(dirs[0].equals("W")){
                    nc--;
                }else if(dirs[0].equals("E")){
                    nc++;
                }

                // 4. 공원 범위를 벗어나는지 검사
                if(nr < 0 || nr >= map.length ||
                   nc < 0 || nc >= map[0].length){
                    canMove = false;
                    break;
                }

                // 5. 장애물 검사
                if(map[nr][nc] == 'X'){
                    canMove = false;
                    break;
                }
            }

            // 6. 모든 이동에 성공했다면 실제 위치 갱신
            if(canMove){
                start[0] = nr;
                start[1] = nc;
            }
        }

        // 7. 최종 위치 반환
        return start;
    }
}