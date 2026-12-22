import java.io.*;
import java.util.*;

public class Workflow {
    static class Block {
        int id;
        String word;
        int r1, c1, r2, c2;

        Block(int id, String word, int r1, int c1, int r2, int c2) {
            this.id = id;
            this.word = word;
            this.r1 = r1;
            this.c1 = c1;
            this.r2 = r2;
            this.c2 = c2;
        }
    }

    static class State {
        int r, c, dir; // dir: 0=up, 1=down, 2=left, 3=right
        State(int r, int c, int dir) {
            this.r = r;
            this.c = c;
            this.dir = dir;
        }
    }

    static int[] dr = {-1, 1, 0, 0};
    static int[] dc = {0, 0, -1, 1};

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String firstLine = br.readLine();
        while (firstLine != null && firstLine.trim().isEmpty()) {
            firstLine = br.readLine();
        }
        if (firstLine == null) return;

        StringTokenizer st = new StringTokenizer(firstLine);
        int R = Integer.parseInt(st.nextToken());
        int C = Integer.parseInt(st.nextToken());

        char[][] grid = new char[R][C];
        for (int i = 0; i < R; i++) {
            String line = br.readLine();
            while (line != null && line.length() < C) {
                line = line + ".";
            }
            for (int j = 0; j < C; j++) {
                grid[i][j] = line.charAt(j);
            }
        }

        int[][] blockId = new int[R][C];
        for (int[] row : blockId) Arrays.fill(row, -1);

        List<Block> blocks = new ArrayList<>();
        int startId = -1, stopId = -1;

        // 1. Saare rectangular blocks aur unke words detect karna
        for (int r = 0; r <= R - 3; r++) {
            for (int c = 0; c <= C - 3; c++) {
                if (grid[r][c] == '#' && blockId[r][c] == -1) {
                    // Check agar ye top-left corner hai kisi 3-row block ka
                    if (grid[r + 1][c] == '#' && grid[r + 2][c] == '#' && grid[r][c + 1] == '#') {
                        int c2 = c;
                        while (c2 + 1 < C && grid[r][c2 + 1] == '#') {
                            c2++;
                        }
                        int r2 = r + 2;

                        // Middle row se word extract karna
                        StringBuilder sb = new StringBuilder();
                        for (int j = c + 1; j < c2; j++) {
                            char ch = grid[r + 1][j];
                            if (ch >= 'A' && ch <= 'Z') {
                                sb.append(ch);
                            }
                        }
                        String word = sb.toString();
                        int id = blocks.size();
                        blocks.add(new Block(id, word, r, c, r2, c2));

                        if (word.equals("START")) startId = id;
                        if (word.equals("STOP")) stopId = id;

                        for (int i = r; i <= r2; i++) {
                            for (int j = c; j <= c2; j++) {
                                blockId[i][j] = id;
                            }
                        }
                    }
                }
            }
        }

        int numBlocks = blocks.size();
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < numBlocks; i++) adj.add(new ArrayList<>());

        // 2. Har block ke boundary se nikalne wali wires ko trace karna
        for (Block b : blocks) {
            boolean[][][] visited = new boolean[R][C][4];
            Queue<State> q = new ArrayDeque<>();

            // Block ke boundary ke bahar adjacent '*' cells find karna
            for (int i = b.r1; i <= b.r2; i++) {
                for (int j = b.c1; j <= b.c2; j++) {
                    if (i == b.r1 || i == b.r2 || j == b.c1 || j == b.c2) {
                        for (int d = 0; d < 4; d++) {
                            int nr = i + dr[d];
                            int nc = j + dc[d];
                            if (nr >= 0 && nr < R && nc >= 0 && nc < C && grid[nr][nc] == '*') {
                                if (!visited[nr][nc][d]) {
                                    visited[nr][nc][d] = true;
                                    q.add(new State(nr, nc, d));
                                }
                            }
                        }
                    }
                }
            }

            // Wire traversal BFS
            while (!q.isEmpty()) {
                State cur = q.poll();
                char ch = grid[cur.r][cur.c];

                if (ch == '~') {
                    // Crossover: sirf usi direction mein seedha aage badh sakte hain
                    int nr = cur.r + dr[cur.dir];
                    int nc = cur.c + dc[cur.dir];
                    if (nr >= 0 && nr < R && nc >= 0 && nc < C) {
                        if (blockId[nr][nc] != -1 && blockId[nr][nc] != b.id) {
                            adj.get(b.id).add(blockId[nr][nc]);
                        } else if (grid[nr][nc] == '*' || grid[nr][nc] == '+' || grid[nr][nc] == '~') {
                            if (!visited[nr][nc][cur.dir]) {
                                visited[nr][nc][cur.dir] = true;
                                q.add(new State(nr, nc, cur.dir));
                            }
                        }
                    }
                } else if (ch == '+') {
                    // Junction: kisi bhi valid direction mein turn kar sakte hain
                    for (int d = 0; d < 4; d++) {
                        int nr = cur.r + dr[d];
                        int nc = cur.c + dc[d];
                        if (nr >= 0 && nr < R && nc >= 0 && nc < C) {
                            if (blockId[nr][nc] != -1 && blockId[nr][nc] != b.id) {
                                adj.get(b.id).add(blockId[nr][nc]);
                            } else if (grid[nr][nc] == '*' || grid[nr][nc] == '+' || grid[nr][nc] == '~') {
                                if (!visited[nr][nc][d]) {
                                    visited[nr][nc][d] = true;
                                    q.add(new State(nr, nc, d));
                                }
                            }
                        }
                    }
                } else if (ch == '*') {
                    // Normal wire: turn kar sakte hain par piche nahi ja sakte (4-directional check)
                    for (int d = 0; d < 4; d++) {
                        int nr = cur.r + dr[d];
                        int nc = cur.c + dc[d];
                        if (nr >= 0 && nr < R && nc >= 0 && nc < C) {
                            if (blockId[nr][nc] != -1 && blockId[nr][nc] != b.id) {
                                adj.get(b.id).add(blockId[nr][nc]);
                            } else if (grid[nr][nc] == '*' || grid[nr][nc] == '+' || grid[nr][nc] == '~') {
                                // ~ par tabhi ja sakte hain jab entry direction valid ho
                                if (!visited[nr][nc][d]) {
                                    visited[nr][nc][d] = true;
                                    q.add(new State(nr, nc, d));
                                }
                            }
                        }
                    }
                }
            }
        }

        // 3. START se STOP tak fewest blocks wala shortest path (BFS)
        int[] parent = new int[numBlocks];
        Arrays.fill(parent, -1);
        boolean[] visBlock = new boolean[numBlocks];
        Queue<Integer> bfs = new ArrayDeque<>();

        bfs.add(startId);
        visBlock[startId] = true;

        while (!bfs.isEmpty()) {
            int u = bfs.poll();
            if (u == stopId) break;
            for (int v : adj.get(u)) {
                if (!visBlock[v]) {
                    visBlock[v] = true;
                    parent[v] = u;
                    bfs.add(v);
                }
            }
        }

        // Path reconstruct karna (START aur STOP ko chhodkar)
        List<String> result = new ArrayList<>();
        int curr = parent[stopId];
        while (curr != -1 && curr != startId) {
            result.add(blocks.get(curr).word);
            curr = parent[curr];
        }
        Collections.reverse(result);

        // Output sirf System.out.print se
        for (int i = 0; i < result.size(); i++) {
            System.out.print(result.get(i));
            if (i + 1 < result.size()) {
                System.out.print(" ");
            }
        }
    }
}