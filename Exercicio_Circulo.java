import java.util.Scanner;

public class Exercicio_Circulo {
    public static void main(String[] args) {
        Scanner Scanner = new Scanner(System.in);
        double PI = 3.141592;

        int opcao;
        double raio;

        System.out.println("Digite a operação (1-Perímetro, 2-Área, 3-Volume): ");
        opcao = Scanner.nextInt();
        System.out.println("Digite o raio: ");
        raio = Scanner.nextDouble();

        switch (opcao) {
            case 1:
                System.out.println("Perímetro = " + (2 * PI * raio));
                break;
            case 2:
                System.out.println("Área = " + (PI * raio * raio));
                break;
            case 3:
                System.out.println("Volume = " + (4.0 / 3 * PI * raio * raio * raio));
                break;
            default:
                System.out.println("Código inválido!");
        }

        Scanner.close();
    }
}