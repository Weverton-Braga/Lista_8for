package Atividades.lista_9_for;

import java.util.Scanner;

public class atv_7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = 1;

        System.out.println("Soma dos números de 1 até número limite digitado pelo usuário");
        System.out.print("Digite o número limite desejado: ");
        int l = sc.nextInt();

        for (int i = 2; i <= l; i++) {
            int soma = n + i;
            System.out.println(n+"+"+i+"="+soma);
            n=soma;
        }
        sc.close();
    }
}
