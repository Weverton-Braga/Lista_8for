package Atividades.lista_9_for;

import java.util.Scanner;

public class atv_11 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n;
        int maior = Integer.MIN_VALUE;

        System.out.println("O sistema vai declarar o maior valor de 5 valores digitados.");

        for (int i = 1; i <= 5; i++) {
            System.out.print(i + "º valor: ");
            n = sc.nextInt();
            if (n > maior) maior = n;
        }
        System.out.println("O maior valor é " + maior);
        sc.close();
    }
}
