import java.util.*;
import java.io.*;

public class Main {
    static ArrayDeque<Mandarin> queue;
    static int [][] grid;
    static int [][] map;
    static int N, K;
    static int [][] move = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        N = Integer.parseInt(st.nextToken());
        K = Integer.parseInt(st.nextToken());
        grid = new int[N][N];
        queue = new ArrayDeque<>();
        map = new int [N][N];

        for(int i = 0; i < N; i++){
            Arrays.fill(map[i], -1);    // -1로 초기화
        }

        for (int i = 0; i < N; i++){
            st = new StringTokenizer(br.readLine());
            for (int j = 0; j < N; j++){
                int tmp = Integer.parseInt(st.nextToken());
                grid[i][j] = tmp;
                if(tmp == 2)    {
                    queue.offer(new Mandarin(i, j));
                    map[i][j] = 0; // 초기 상한 귤
                }
            }
        }
            

        while(!queue.isEmpty()){
            Mandarin m = queue.poll();

            for(int i = 0; i < 4; i++){
                int nr = m.r + move[i][0];
                int nc = m.c + move[i][1];

                if(nr < 0 || nc < 0 || nr >= N || nc >= N)  continue;
                if(grid[nr][nc] != 1)   continue;

                // 일반귤 > 전파
                grid[nr][nc] = 2;
                queue.offer(new Mandarin(nr, nc));
                map[nr][nc] = map[m.r][m.c] + 1;
            }
        }

        // 출력
        for(int i = 0; i < N; i++){
            for(int j = 0; j < N; j++){
                if(grid[i][j] == 1) System.out.print("-2 ");
                else System.out.print(map[i][j] + " ");
            }
            System.out.println();
        }
    }
}

class Mandarin{
    int r;
    int c;

    public Mandarin(int r, int c){
        this.r = r;
        this.c = c;
    }
}