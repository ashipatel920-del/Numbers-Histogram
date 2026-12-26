import java.util.Scanner;
 
public class problemN {
    public static void main(String[] args) {
 
        Scanner sc = new Scanner(System.in);
 
        String s = sc.next();
        int n = sc.nextInt();
 
        for (int i = 1; i <= n; i++) {
 
            int num = sc.nextInt();
 
            for (int j = 1; j <= num; j++) {
                System.out.print(s);
            }
 
            System.out.println();
        }
    }
}
