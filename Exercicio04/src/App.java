//Fillipe Símei Souza Ribeiro
//1261940446

import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner fs = new Scanner(System.in);

        System.out.println("Digite N:");
        int n = fs.nextInt();

        if (n <= 0) {
            System.out.println("Valor inválido. N deve ser maior que zero.");
        } else {
            int contador = 1;
            while (contador <= n) {
                System.out.println(contador);
                contador++;
            }
            System.out.println("Contagem concluída.");
        }

        fs.close();
    }
}