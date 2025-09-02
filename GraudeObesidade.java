
import java.util.Scanner;

public class GraudeObesidade {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite seu peso (kg): ");
        float peso = scanner.nextFloat();
        System.out.println("Digite sua altura (m): ");
        float altura = scanner.nextFloat();

        float imc = peso / (altura * altura);
        System.out.println("Seu IMC é: " + imc);

        if (imc < 26) {
            System.out.println("Normal");
        } else if (imc >= 26  && imc < 30) {
            System.out.println("Obeso");
        } else if (imc >= 30 && imc < 40) {
            System.out.println("Obeso Mórbido");
        } else {
            System.out.println("Obesidade Nível Thais Carla");
        }
    }
}
