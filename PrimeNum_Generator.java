import java.util.Scanner;

public class PrimeNum_Generator {
    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);

        System.out.print("Enter Lower Limit: ");
        int l= sc.nextInt();

        System.out.print("Enter Upper Limit: ");
        int u= sc.nextInt();

        for (int i=l; i<=u; i++){
            int prime=1;
            for(int j=2; j<=Math.sqrt(i); j++){
                if (i%j==0) prime =0;
            }
            if (prime == 1 && i>1){
                System.out.println(i);
            }
        }
        sc.close();
    }

}
