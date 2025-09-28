import java.util.Scanner;

public class Exercicio_Máquina {
    public static void main(String[] args) {
        Scanner Scanner = new Scanner(System.in);

        int compra, pago, troco;
        System.out.println("Digite o valor da compra: ");
        compra = Scanner.nextInt();
        System.out.println("Digite o valor pago: ");
        pago = Scanner.nextInt();

        if (pago < compra) {
            System.out.println("Ta duro?");
        } else {
            troco = pago - compra;
            System.out.println("Troco = " + troco);

            int n50 = troco / 50;
            troco = troco % 50;

            int n20 = troco / 20;
            troco = troco % 20;

            int n10 = troco / 10;
            troco = troco % 10;

            int n5 = troco / 5;
            troco = troco % 5;

            int n2 = troco / 2;
            troco = troco % 2;

            int n1 = troco;

            System.out.println("Notas de 50: " + n50);
            System.out.println("Notas de 20: " + n20);
            System.out.println("Notas de 10: " + n10);
            System.out.println("Notas de 5: " + n5);
            System.out.println("Notas de 2: " + n2);
            System.out.println("Notas de 1: " + n1);
        }

        Scanner.close();
    }
}