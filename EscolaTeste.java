import java.util.Scanner;

public class EscolaTeste {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite seu nome: ");
        String nome = scanner.nextLine();

        System.out.println("Digite sua nota A: ");
        float notaA = scanner.nextFloat();
        System.out.println("Digite sua nota B: ");
        float notaB = scanner.nextFloat();
        System.out.println("Digite sua nota C: ");
        float notaC = scanner.nextFloat();
        System.out.println("Nota prova Extra: ");
        float notaExtra = scanner.nextFloat();

        System.out.println("Diga sua frequencia: ");
        byte frequencia = scanner.nextByte();
float media = (notaA + notaB + notaC) / 3;
System.out.println("A média do aluno " + nome + " é: " + media);

if (notaExtra >= 6) {
    System.out.println("Aprovado (pela prova extra)");
} else if (frequencia < 75) {
    System.out.println("Reprovado por falta e não conseguiu a nota mínima no teste");
} else if (media >= 6) {
    System.out.println("Aprovado");
} else if (media >= 5) {
    System.out.println("Recuperação");
} else {
    System.out.println("Reprovado e não conseguiu a nota mínima no teste");
}
        scanner.close();
    }
}


