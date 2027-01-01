import java.util.*;
import java.io.*;

public class Main {
    static int N, K;
    static int [][] grid;
    static int r, c, x;
    static int [][] move = {{-1,0},{1,0},{0,-1},{0,1}};

    static ArrayDeque<Node> queue;
    static boolean [][] visited;
    

    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        N = Integer.parseInt(st.nextToken());
        K = Integer.parseInt(st.nextToken());

        grid = new int [N][N];
        for(int i = 0; i < N; i++){
            grid[i] = Arrays.stream(br.readLine().split(" ")).mapToInt(Integer::parseInt).toArray();
        }

        st = new StringTokenizer(br.readLine());
        r = Integer.parseInt(st.nextToken()) - 1;
        c = Integer.parseInt(st.nextToken()) - 1;
        x = grid[r][c];

        while(K --> 0){ // 종료 조건
            visited = new boolean [N][N];
            queue = new ArrayDeque<>();
             
            int nr = Integer.MAX_VALUE;
            int nc = Integer.MAX_VALUE;
            int nx = Integer.MIN_VALUE;
            
            queue.offer(new Node(r, c));
            visited[r][c] = true;

            // 하나의 x에 대한 순회
            while(!queue.isEmpty()){
                Node cur = queue.poll();
                
                for(int i = 0; i < 4; i++){
                    int tr = cur.r + move[i][0];
                    int tc = cur.c + move[i][1];
                    
                    if(tr < 0 || tc < 0 || tr >= N || tc >= N)  continue;
                    if(grid[tr][tc] >= x)   continue;
                    if(visited[tr][tc]) continue;

                    queue.offer(new Node(tr, tc));
                    visited[tr][tc] = true;

                    if(grid[tr][tc] == nx){ // 동일한 경우
                        if(tr < nr){
                            nr = tr;
                            nc = tc;
                        }else if (tr == nr){
                            if(tc < nc){
                                nc = tc;
                            }
                        }
                    }else if(grid[tr][tc] > nx){    // 새로운 최댓값
                        nr = tr;
                        nc = tc;
                        nx = grid[tr][tc];
                    }
                }
            }

            if(nr == Integer.MAX_VALUE) break;

            r = nr;
            c = nc;
            x = nx;
            //System.out.println(r + " " + c + " " + x);
        }

        System.out.println((r+1) + " " + (c+1));
    }
}

class Node{
    int r;
    int c;

    public Node(int r, int c){
        this.r = r;
        this.c = c;
    }
}