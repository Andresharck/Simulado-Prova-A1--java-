import java.util.Scanner;

public class simulado {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int[] notas = { 200, 100, 50, 20, 10, 5, 2, 1 };
        System.out.println("-------Padaria Paiva-------");

        System.out.println("Digite o nome do cliente: ");
        String nome = sc.nextLine();

        System.out.println("Qual o valor da compra ? ");
        double valor = sc.nextDouble();

        System.out.println("Qual o valor pago pelo clinte ? ");
        double pagamento = sc.nextDouble();

        int troco = (int) (pagamento - valor);
        int trocoOriginal = troco;

        System.out.println("nome do cliente " + nome + "ValorTotal da compra " + valor + "Valor pago " + pagamento);

        if (pagamento >= valor) {
            System.out.println("Troco do cliente " + troco);

            for (int i = 0; i < notas.length; i++) {

                int quantidade = (troco / notas[i]);
                troco = troco % notas[i];

                if (quantidade > 0) {
                    System.out.println(quantidade + "X R$" + notas[i]);

                }

            }

            System.out.println("Seu troco: " + trocoOriginal);
        } else {
            System.out.println("Valor insuficiente para realizar as suas compras: ");

        }
            sc.close();
    }
}
