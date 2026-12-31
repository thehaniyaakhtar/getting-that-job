import java.io.*;

public class Main{
    static void printMessage(int n){
        for(int i = 1; i <= n; i++){
            System.out.println("I am learning functions");
        }
    }

    public static void main(String[] args) throws IOException{

        BufferedReader br = new BufferedReader(
            new InputStreamReader(System.in)
        );

        int n = Integer.parseInt(br.readLine());

        printMessage(n);
        
    }
}
