# NumerosArray

Este é um programa simples em Java que recebe 10 números do usuário, armazena-os em um array e, ao final, exibe:

- A quantidade de números pares
- O maior número digitado
- A quantidade de números negativos

## Como funciona

1. O programa solicita ao usuário 10 números inteiros.
2. Os números são armazenados em um array.
3. Após o preenchimento do array, o programa:
   - Conta quantos números são pares
   - Encontra o maior número informado
   - Conta quantos números são negativos

## Exemplo de execução

```
Digite o número 1: 5
Digite o número 2: -3
Digite o número 3: 8
Digite o número 4: 0
Digite o número 5: -7
Digite o número 6: 2
Digite o número 7: 11
Digite o número 8: 4
Digite o número 9: -1
Digite o número 10: 6
Quantidade de números pares: 5
Maior número: 11
Quantidade de números negativos: 3
```

## Como executar

1. Certifique-se de ter o Java instalado em sua máquina.
2. Salve o código em um arquivo chamado `NumerosArray.java`.
3. Compile o programa:
   ```
   javac NumerosArray.java
   ```
4. Execute:
   ```
   java NumerosArray
   ```

## Código

```java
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
```

## Licença

Este projeto é de uso livre para fins educacionais.
