package Training.Java.Core.Beecrowd;

import java.util.Scanner;

public class Simple_product {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        int valor_1 = scanner.nextInt();
        int valor_2= scanner.nextInt();

        int PROD = (valor_1) * (valor_2);


        System.out.println("PROD = "+PROD);
    }
}
