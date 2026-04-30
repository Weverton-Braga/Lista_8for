package Atividades.lista_9_for;

import java.util.Scanner;

public class atv_10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n, i;
        int soma = 0;
        double media;

        System.out.println("Digite 5 números, o sistema vai calcular a média deles.");

        for (i = 1; i <= 5; i++) {
            System.out.print("Digite o " + i + "º número: ");
            n = sc.nextInt();
            soma = soma + n;
        }
        media = (double) soma/(i-1);
        System.out.printf("A média dos números é %.2f%n",media);
        sc.close();
    }
}
