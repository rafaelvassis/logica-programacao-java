// Escreva um programa que leia o lado de um quadrado e imprima o seu perímetro, área e diagonal.

public static void main(String[] args) {
    Scanner ler = new Scanner(System.in);

    System.out.print("Informe o valor do lado do quadrado: ");
    double lado = ler.nextDouble();

    double perimetro = 4 * lado;
    double area = lado * lado;
    double diagonal = lado * Math.sqrt(2);

    System.out.printf("Perímetro: %.2f%n" + "Área: %.2f%n" + "Diagonal: %.2f", perimetro, area, diagonal);

    ler.close();
}