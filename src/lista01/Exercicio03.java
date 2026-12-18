// Escreva um programa que leia a base e a altura de um retângulo e
// imprima o seu perímetro,  área e diagonal.

public static void main(String[] args) {
    Scanner ler = new Scanner(System.in);

    System.out.print("Informe o tamanho da base do retângulo: ");
    double base = ler.nextDouble();

    System.out.print("Informe o tamnho da altura do retângulo: ");
    double altura = ler.nextDouble();

    double perimetro = 2 * (base + altura);
    double area = base * altura;
    double diagonal = Math.sqrt((base*base) + (altura*altura));

    System.out.printf("Perímetro: %.2f%n Área: %.2f%n Diagonal: %.2f", perimetro, area, diagonal);

    ler.close();
}