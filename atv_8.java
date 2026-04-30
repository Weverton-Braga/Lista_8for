package Atividades.lista_9_for;

import java.util.Scanner;

public class atv_8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite um número, o sistema vai exibir a sua tabuada de 1 a 10: ");
        int n = sc.nextByte();

        for (int i = 1; i <= 10; i++) {
            int mult = n * i;
            System.out.println(n + "*" + i + "=" + mult);
        }
        sc.close();
    }
}
