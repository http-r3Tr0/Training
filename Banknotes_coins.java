package Training.Java.Core.Beecrowd;

import java.util.Scanner;

public class Banknotes_coins {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        float valor = scanner.nextFloat();

        for (int i = 0; i < 0; i++){
            if (valor > 100){
                valor = valor/100;
            }
        }
    }
}
