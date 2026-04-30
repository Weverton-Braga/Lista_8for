package Atividades.lista_9_for;

import java.util.Scanner;

public class atv_3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Contador crescente de 1 até o número declarado.");
        System.out.print("Digite até o número que o contador deve finalizar: ");
        int n = sc.nextInt();
        for (int i = 1; i <= n; i++) {
            System.out.println(i);
        }
        sc.close();
    }
}
