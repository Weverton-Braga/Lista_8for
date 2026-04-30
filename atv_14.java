package Atividades.lista_9_for;

import java.util.Scanner;

public class atv_14 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n;
        int soma = 0;

        System.out.println("Digite 6 números, o sistema vai somar somente os números positivos.");

        StringBuilder exp = new StringBuilder();
        for (int i = 1; i <= 6; i++) {
            System.out.print("Digite o " + i + "º número: ");
            n = sc.nextInt();
            if (n > 0) {
                exp.append(n);
                exp.append("+");
                soma += n;
            }
        }
        if (exp.isEmpty()) {
            System.out.println(0 + "=" + 0);
        } else {
            exp.deleteCharAt(exp.length() - 1);
            exp.append("=" + soma);
            System.out.println(exp);
        }
    }
}
