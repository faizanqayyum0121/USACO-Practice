/*
 * Problem: Block Game
 * Platform: USACO Guide
 * Status: Accepted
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
        //define list of letters in alphabet to check against
        String[] alpha = {"a","b","c","d","e","f","g","h","i","j","k",
                "l","m","n","o","p","q","r","s","t","u","v","w","x","y","z"};
        //define list to store maxes
        int[] maxes = new int[26];
        for(int i = 0; i < n; i++){
            st = new StringTokenizer(br.readLine());
            words[0][i] = st.nextToken();
            words[1][i] = st.nextToken();
            for(int j = 0; j < 26; j++){
                String letter = alpha[j];
                int frontCount = 0;
                int backCount = 0;
                for(int e = 0; e < words[0][i].length(); e++){
                    if(words[0][i].substring(e, e+1).equals(letter)){
                        frontCount++;
                    }
                }
                for(int e = 0; e < words[1][i].length(); e++){
                    if(words[1][i].substring(e, e+1).equals(letter)){
                        backCount++;
                    }
                }
                maxes[j] = maxes[j] + Math.max(frontCount, backCount);
            }
        }
        for(int minNeeded : maxes){
            out.println(minNeeded);
        }
        out.close();
    }
}