import java.io.*;
import java.io.*;

public class Main{
    public static void main(String[] args) throws IOException{

        BufferedReader br = new BufferedReader(
            new InputStreamReader(System.in)
        );

        int n = Integer.parseInt(br.readLine());
        int original = n;

        int reverse = 0;

        while(n != 0){
            int digit = n%10;
            reverse = reverse*10 + digit;
            n = n / 10;
        }

        if(reverse == original){
            System.out.print("YES");
        }
        else{
            System.out.print("NO");
        }
    }
}
