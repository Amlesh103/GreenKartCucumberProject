package cucumberoptions;

import java.util.Scanner;

public class Factorial {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the factorial number ");

        int num = sc.nextInt();
        int f =1;
        for(int i = num; i>=1; i--){
             f= f* i;
             num--;
        }
        System.out.println("Factorial is " + f);
    }
}
