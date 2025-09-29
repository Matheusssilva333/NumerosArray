import java.util.Scanner;

public class NumerosArray {
    public static void main(String[] args) {
        int[] numeros = new int[10];
        int pares = 0;
        int negativos = 0;
        int maior;

        Scanner scanner = new Scanner(System.in);

        // Recebe os números
        for (int i = 0; i < numeros.length; i++) {
            System.out.print("Digite o número " + (i + 1) + ": ");
            numeros[i] = scanner.nextInt();
        }

        maior = numeros[0]; // Inicializa com o primeiro elemento

        // Processa o array
        for (int i = 0; i < numeros.length; i++) {
            if (numeros[i] % 2 == 0) {
                pares++;
            }
            if (numeros[i] < 0) {
                negativos++;
            }
            if (numeros[i] > maior) {
                maior = numeros[i];
            }
        }

        // Exibe os resultados
        System.out.println("Quantidade de números pares: " + pares);
        System.out.println("Maior número: " + maior);
        System.out.println("Quantidade de números negativos: " + negativos);

        scanner.close();
    }
}
