package Atividades.lista_9_for;

import java.util.Scanner;

public class atv_9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n;

        do {
            System.out.print("Digite um número para calcular seu fatorial: ");
            n = sc.nextInt();
            if (n < 0) {
                System.out.println("Fatorial não é definido para números negativos.");
            }
        } while (n < 0);

        long fat = 1;

        if (n == 0) {
            System.out.println("0! = 1");
        } else {
            for (int i = 1; i <= n; i++) {
                fat *= i;

                StringBuilder exp = new StringBuilder();
                for (int j = 1; j <= i; j++) {
                    exp.append(j);
                    if (j < i) exp.append(" * ");
                }
                System.out.println(i + " != " + exp + " = " + fat);
            }
        }
        sc.close();
    }
}
