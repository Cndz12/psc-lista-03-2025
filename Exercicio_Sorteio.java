import java.util.Scanner;
import java.util.Random;

public class Exercicio_Sorteio {
    public static void main(String[] args) {
        Scanner Scanner = new Scanner(System.in);
        Random Random = new Random();

        int n1, n2;
        System.out.println("Digite o primeiro número: ");
        n1 = Scanner.nextInt();
        System.out.println("Digite o segundo número: ");
        n2 = Scanner.nextInt();

        int menor, maior;
        if (n1 < n2) {
            menor = n1;
            maior = n2;
        } else {
            menor = n2;
            maior = n1;
        }

        System.out.println("Maior: " + maior);
        System.out.println("Menor: " + menor);

        int sorteado = Random.nextInt(maior - menor + 1) + menor;
        System.out.println("Número sorteado: " + sorteado);

        if (sorteado % 2 == 0) {
            System.out.println("O número é par.");
        } else {
            System.out.println("O número é ímpar.");
        }
        
        
        Scanner.close();
    }
}