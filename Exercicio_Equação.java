import java.util.Scanner;

public class Exercicio_Equação {
    public static void main(String[] args) {
        Scanner Scanner = new Scanner(System.in);

        double a, b, c;
        System.out.println("Digite o valor de a: ");
        a = Scanner.nextDouble();
        System.out.println("Digite o valor de b: ");
        b = Scanner.nextDouble();
        System.out.println("Digite o valor de c: ");
        c = Scanner.nextDouble();

        if (a == 0 && b == 0 && c != 0) {
            System.out.println("Coeficientes informados incorretamente.");
        } else if (a == 0 && b != 0) {
            double raiz = -c / b;
            System.out.println("Essa é uma equação de 1º grau.");
            System.out.println("Raiz = " + raiz);
        } else {
            double delta = b * b - 4 * a * c;

            if (delta < 0) {
                System.out.println("Esta equação não possui raízes reais.");
            } else if (delta == 0) {
                double r = -b / (2 * a);
                System.out.println("Duas raízes iguais: " + r);
            } else {
                double r1 = (-b + Math.sqrt(delta)) / (2 * a);
                double r2 = (-b - Math.sqrt(delta)) / (2 * a);
                System.out.println("Raiz 1 = " + r1);
                System.out.println("Raiz 2 = " + r2);
            }
        }

        Scanner.close();
    }
}