/*
 * Problem: The Bovine Shuffle
 * Platform: USACO Guide
 * Status: Accepted
 * Date:11/28/2026
 */
import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter out = new PrintWriter(System.out);

        StringTokenizer st = new StringTokenizer(br.readLine());

        int n = Integer.parseInt(st.nextToken());
        List<Integer> positions = new ArrayList<>();
        List<Long> ids = new ArrayList<>();
        st = new StringTokenizer(br.readLine());
        for(int i = 0; i < n; i++){
            positions.add(Integer.parseInt(st.nextToken())-1);
        }
        st = new StringTokenizer(br.readLine());
        for(int i = 0; i < n; i++){
            ids.add(Long.parseLong(st.nextToken()));
        }
        for(int j = 0; j < 3; j++) {
            List<Long> ordered = new ArrayList<>();
            for (int i = 0; i < n; i++) {
                ordered.add(ids.get(positions.indexOf(i)));
            }
            ids = ordered
        }
        for(int i = 0; i < n; i++){
            out.print(ids.get(i));
        }
        out.close();
    }
}