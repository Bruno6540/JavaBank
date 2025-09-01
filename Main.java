import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String nome = "Bruno Fernandes Silva";
        String conta = "Corrente";
        double saldo = 2500.00;
        int escolha = 0;

        System.out.println("************************************");
        System.out.println("\nDados do Cliente: \n");
        System.out.println("Nome:              " + nome);
        System.out.println("Tipo conta:        " + conta);
        System.out.println("Saldo inicial:     " + saldo);
        System.out.println("************************************\n");

        while (escolha != 4) {
            System.out.println("\nOperações\n");
            System.out.println("1- Consultar saldo");
            System.out.println("2- Receber valor");
            System.out.println("3- Transferir valor");
            System.out.println("4- Sair\n");
            System.out.println("Digite a opção desejada: ");
            escolha = scanner.nextInt();

            if (escolha == 1) {
                System.out.println("Seu saldo é de: " + saldo);
            } else if (escolha == 2) {
                System.out.println("informe o valor a receber: ");
                double receber = scanner.nextDouble();
                System.out.println("Saldo atualizado: " + (saldo + receber));
                saldo += receber;
            } else if (escolha == 3) {
                System.out.println("informe o valor para transferir: ");
                double transferir = scanner.nextDouble();
                System.out.println("Saldo atualizado: " + (saldo - transferir));
                saldo -= transferir;
            } else if (escolha == 4) {
                System.out.println("Fim da operação");
            } else {
                System.out.println("Escolha uma opção válida");
            }
        }
        scanner.close();
    }
}