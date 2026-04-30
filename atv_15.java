package Atividades.lista_9_for;

import java.util.Scanner;

public class atv_15 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n;
        int cont = 0;

        System.out.println("Digite 8 números, o sistema vai falar quantos dos números digitados são maiores que 50.");

        for (int i = 1; i<=8; i++){
            System.out.print("Digite o "+i+"º número: ");
            n = sc.nextInt();
            if (n>50) cont++;
        }
        System.out.println(cont+" números são maiores que 50.");
    }
}
