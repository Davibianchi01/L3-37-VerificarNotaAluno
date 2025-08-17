import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        char[] gabarito = new char[10];
        System.out.println("Digite o gabarito da prova (10 questões):");
        for (int i = 0; i < 10; i++) {
            System.out.print("Questão " + (i + 1) + ": ");
            gabarito[i] = Character.toUpperCase(scanner.next().charAt(0));
        }

        int maiorAcerto = 0;
        int menorAcerto = 10;
        int totalAlunos = 0;
        int somaNotas = 0;

        while (true) {
            totalAlunos++;
            int acertos = 0;
            System.out.println("\nAluno " + totalAlunos + " respondendo:");

            for (int i = 0; i < 10; i++) {
                System.out.print("Questão " + (i + 1) + ": ");
                char resposta = Character.toUpperCase(scanner.next().charAt(0));
                if (resposta == gabarito[i]) {
                    acertos++;
                }
            }

            System.out.println("Total de acertos: " + acertos);
            somaNotas += acertos;
            if (acertos > maiorAcerto) maiorAcerto = acertos;
            if (acertos < menorAcerto) menorAcerto = acertos;

            System.out.print("Outro aluno vai utilizar o sistema? (S/N): ");
            char opcao = Character.toUpperCase(scanner.next().charAt(0));
            if (opcao != 'S') break;
        }

        System.out.println("\n=== Estatísticas da Turma ===");
        System.out.println("Maior acerto: " + maiorAcerto);
        System.out.println("Menor acerto: " + menorAcerto);
        System.out.println("Total de alunos: " + totalAlunos);
        System.out.printf("Média das notas: %.2f\n", (double)somaNotas / totalAlunos);
    }
}
