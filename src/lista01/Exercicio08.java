// Escreva um programa que leia o valor gasto com as despesas realizadas em um restaurante e
// um percentual de gorjeta, definida pelo consumidor. Imprima o valor da gorjeta e o valor total a ser
// pago (despesa mais gorjeta).

public static void main(String[] args) {
    Scanner ler = new Scanner(System.in);

    System.out.print("Digite o valor gasto no restaurante: ");
    double valorGasto = ler.nextDouble();

    System.out.print("Digite o percentual da gorjeta: ");
    double percentualGorjeta = ler.nextDouble() / 100;

    System.out.println("\nCalculando...");

    double valorGorjeta = valorGasto * percentualGorjeta;
    double valorTotal = valorGasto + valorGorjeta;

    System.out.printf("\nValor da Gorjeta: R$ %.2f\n", valorGorjeta);
    System.out.printf("Valor total: R$ %.2f\n", valorTotal);

    ler.close();
}