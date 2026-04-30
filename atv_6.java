package Atividades.lista_9_for;

public class atv_6 {
    public static void main(String[] args) {
        int n = 1;

        System.out.println("Soma dos números de 1 até 10");

        for (int i = 2; i <= 10; i++) {
            int soma = n + i;
            System.out.println(n+"+"+i+"="+soma);
            n=soma;
        }
    }
}
