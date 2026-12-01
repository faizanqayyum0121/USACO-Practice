/*
 * Problem: Block Game
 * Platform: USACO Guide
 * Status:
 * Date:12/01/2026
 */
import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter out = new PrintWriter(System.out);

        StringTokenizer st = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st.nextToken());
        String[][] words = new String[2][n];
        for(int i = 0; i < n; i++){
            st = new StringTokenizer(br.readLine());
            words[0][i] = st.nextToken();
            words[1][i] = st.nextToken();
        }
        out.close();
    }
}