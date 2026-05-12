package Training.Java.Core.Beecrowd;

import java.text.DecimalFormat;
import java.util.Scanner;

public class Average {
    static void main() {
        Scanner scanner = new Scanner(System.in);
//aaaa


        float A = scanner.nextFloat();

        float B = scanner.nextFloat();

        boolean valor_certo = false;

        while (valor_certo != true){
            if (A > 10 || B > 10){
                System.out.println("Tente novamente");
                return;
            } else {
                double Media = ((A * 3.5) + (B * 7.5)) / 11;
                DecimalFormat Resultado = new DecimalFormat("0.00000");

                System.out.println("MEDIA = "+Resultado.format(Media));
            }
        valor_certo = true;
        } scanner.close();
    }
}
