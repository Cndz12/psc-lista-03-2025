import java.util.Scanner;

public class Exercicio_Simbolos {
    public static void main(String[] args) {
        Scanner Scanner = new Scanner(System.in);

        double n1, n2;
        Character opcao;

        System.out.println("Digite o primeiro número: ");
        n1 = Scanner.nextDouble();
        System.out.println("Digite o segundo número: ");
        n2 = Scanner.nextDouble();
        System.out.println("Digite a operação (+, -, *, /, ^): ");
        opcao = Scanner.next().charAt(0);

        switch (opcao) {
            case '+':
                System.out.println("Resultado = " + (n1 + n2));
                break;
            case '-':
                System.out.println("Resultado = " + (n1 - n2));
                break;
            case '*':
                System.out.println("Resultado = " + (n1 * n2));
                break;
            case '/':
                if (n2 != 0) {
                    System.out.println("Resultado = " + (n1 / n2));
                } else {
                    System.out.println("Erro: divisão por zero.");
                }
                break;
            case '^':
                double rep = 1;
                for (int i = 0; i < (int)n2; i++) {
                    rep = rep * n1;
                }
                System.out.println("Resultado = " + rep);
                break;
            default:
                System.out.println("Operação inválida!");
        }

        Scanner.close();
    }
}