import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(
            new InputStreamReader(System.in)
        );

        int n = Integer.parseInt(br.readLine());

        StringTokenizer st = new StringTokenizer(br.readLine());

        int pos = 0;
        int neg = 0;
        int even = 0;
        int odd = 0;

        for (int i = 0; i < n; i++) {

            int num = Integer.parseInt(st.nextToken());

            if (num > 0) pos++;
            else if (num < 0) neg++;

            if (num % 2 == 0) even++;
            else odd++;
        }

        System.out.println(pos + " " + neg + " " + even + " " + odd);
    }
}
