// Desenvolver um algoritmo ou programa em Java que leia um número inteiro e verifique se o
// número é divisível por 5 e por 3 ao mesmo tempo.

public static void main() {
    Scanner input = new Scanner(System.in);

    System.out.print("Informe um número inteiro: ");
    int numero = input.nextInt();

    System.out.printf("%nVerificando se o número %d é divisível por 5 e por 3 ao mesmo tempo... %n%n", numero);

    if (numero % 3 == 0 &&  numero % 5 == 0) {
        System.out.printf("O número %d é divisível%n", numero);
    } else {
        System.out.printf("O número %d não é divisível %n", numero);
    }

    input.close();
}