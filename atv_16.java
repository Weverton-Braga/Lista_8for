package Atividades.lista_9_for;

public class atv_16 {
    public static void main(String[] args) {
        StringBuilder exp = new StringBuilder();
        int n1 = 0;
        int n2 = 1;

        System.out.println("Os 10 primeiros números da sequência de Fibonacci.");

        for (int i = 1; i <= 10; i++) {
            int soma = n1 + n2;
            n1 = n2;
            n2 = soma;
            exp.append(soma);
            if (i<10)exp.append(", ");
        }
        System.out.println(exp);
    }
}
