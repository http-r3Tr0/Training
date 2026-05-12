package Training.Java.Core.Beecrowd;

import java.util.Scanner;

public class Soma_simples {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        int A = scanner.nextInt();
        int B = scanner.nextInt();

        int calc = A + B;
        int SOMA = calc;
        scanner.close();
        System.out.println("SOMA = "+SOMA);

    }

}
