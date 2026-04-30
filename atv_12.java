package Atividades.lista_9_for;

import java.util.Scanner;

public class atv_12 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n;
        int menor = Integer.MAX_VALUE;

        System.out.println("O sistema vai declarar o menor valor de 5 valores digitados.");

        for (int i = 1; i <= 5; i++) {
            System.out.print(i + "º valor: ");
            n = sc.nextInt();
            if (n < menor) menor = n;
        }
        System.out.println("O menor valor é " + menor);
        sc.close();
    }
}
