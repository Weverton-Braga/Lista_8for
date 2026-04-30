package Atividades.lista_9_for;

import java.util.Scanner;

public class atv_13 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n;
        int cont = 0;

        System.out.println("Digite 10 números, o sistema vai contar quandos não pares.");

        for (int i = 1; i <= 10; i++) {
            System.out.print("Digite o " + i + "º número: ");
            n = sc.nextInt();
            if (n % 2 == 0) cont++;
        }
        System.out.println(cont+" números são pares.");
    }
}
