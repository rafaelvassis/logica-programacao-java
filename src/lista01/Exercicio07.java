// Faça um programa que leia um valor em reais e a cotação do dólar. Em seguida, imprima o
// valor correspondente em dólares (exiba o resultado com duas casas decimais).

public static void main(String[] args) {
    Scanner ler = new Scanner(System.in);

    System.out.print("Informe o valor em reais: ");
    double valorReais = ler.nextDouble();

    System.out.print("Informe a cotação do dólar: ");
    double cotacao = ler.nextDouble();

    double valorDolar = valorReais * cotacao;

    System.out.printf("R$ %.2f equivalem a: US$ %.2f\n", valorReais, valorDolar);

    ler.close();
}