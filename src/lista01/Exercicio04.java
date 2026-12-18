// Escreva um programa que leia uma temperatura em graus Fahrenheit,
// calcule e mostre-a convertida em graus Celsius.

public static void main(String[] args) {
    Scanner ler = new Scanner(System.in);

    System.out.print("Informe a temperatura em graus Fahrenheit: ");
    double fahrenheit = ler.nextDouble();

    double celsius = (fahrenheit - 32) * 5 / 9;

    System.out.printf("%.2f ªF equivalem a %.2f ºC.", fahrenheit, celsius);

    ler.close();
}