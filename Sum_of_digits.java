import java.io.*;
import java.io.*;

public class Main{
    public static void main(String[] args) throws IOException{

        BufferedReader br = new BufferedReader(
            new InputStreamReader(System.in)
        );

        int n = Integer.parseInt(br.readLine());

        n = Math.abs(n);

        int sum = 0;

        while(n > 0){
            int digit = n % 10;
            sum += digit;
            n = n / 10;
        }

        System.out.print(sum);
    }
}
