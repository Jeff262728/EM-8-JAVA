
import java.util.Scanner;

 class Usuario {
    static void main() {

        Scanner scanner = new Scanner(System.in);

        // 1. Receber o nome do usuário
        System.out.print("Digite seu nome: ");
        String nome = scanner.nextLine();

        // 2. Receber um número positivo
        System.out.print("Digite um número positivo: ");
        int n = scanner.nextInt();

        // 3. Contagem crescente de 0 até n
        System.out.println("\nContagem crescente:");
        for (int i = 0; i <= n; i++) {
            System.out.println(i);
        }

        // 4. Contagem decrescente de n até 0
        System.out.println("\nContagem decrescente:");
        for (int i = n; i >= 0; i--) {
            System.out.println(i);
        }

        // 5 e 6. Verificar o tamanho do nome

        if (nome.replace(" ", "").length() > 6) {

            for (int i = 0; i < n; i++) {
                System.out.println(nome);
            }

        } else {
            System.out.println(nome);
        }

        scanner.close();
    }
}

