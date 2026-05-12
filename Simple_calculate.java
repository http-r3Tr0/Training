package Training.Java.Core.Beecrowd;

import java.util.Scanner;
import java.text.DecimalFormat;

public class Simple_calculate {
    static void main() {
        Scanner scanner = new Scanner(System.in);

        String cod = scanner.next();
        int quantidade = scanner.nextInt();
        float valor = scanner.nextFloat();

        String cod2 = scanner.next();
        int quantidade2 = scanner.nextInt();
        float valor2 = scanner.nextFloat();

       float Valor_final = (valor*quantidade) + (valor2*quantidade2);
        DecimalFormat formato = new DecimalFormat("0.00");
        System.out.println("VALOR A PAGAR: R$ "+formato.format(Valor_final));
    }
}
