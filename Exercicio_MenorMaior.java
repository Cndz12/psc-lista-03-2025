import java.util.Scanner;


public class Exercicio_MenorMaior
{
	public static void main(String[] args) {
	   Scanner scanner = new Scanner(System.in);
	   
	   System.out.println("Digite o primeiro número: ");
	   int a = scanner.nextInt();
	   
	   System.out.println("Digite o sugundo número: ");
	   int b = scanner.nextInt();
	   
	   System.out.println("Digite o terceiro número: ");
	   int c = scanner.nextInt();
	   
	   int maior = a;
	   if (b > maior) maior = b;
	   if (c > maior) maior = c;
	   
	   int menor = a;
	   if (b < menor) menor = b;
	   if (c < menor) menor = c;
	   
	   double media = (a + b + c)/3;
	   
	   System.out.println("Maior número: " + maior);
	   System.out.println("Menor número: " + menor);
	   System.out.println("Média aritmética: " + media);
	   
	      scanner.close();    
	}
}