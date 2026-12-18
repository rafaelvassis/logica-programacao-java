// Escreva um programa que leia um número inteiro com três dígitos (no formato CDU - centena, dezena e unidade)
// e mostre o número invertido (no formato UDC). Dica: use os operadores de divisão e resto.

public static void main(String[] args) {
    Scanner input = new Scanner(System.in);

    System.out.print("Informe um número inteiro com 3 dígitos (CDU): ");
    int num = input.nextInt();

    int centena = num / 100;
    int dezena = (num % 100) / 10;
    int unidade = num % 10;

    int numInvertido = (unidade * 100) + (dezena * 10) + centena;

    System.out.printf("Número invertid (UDC): %03d\n", numInvertido);

    input.close();
}