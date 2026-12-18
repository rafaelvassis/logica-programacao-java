// Leia um ângulo em graus e apresente-o convertido em radianos.
// A fórmula de conversão é R = G * π/180, sendo G o ângulo em graus e R em radianos e π = 3.141592.

public static void main(String[] args) {
    Scanner input = new Scanner(System.in);
    double pi = 3.141592;

    System.out.print("Informe o valor do ângulo (em graus): ");
    double anguloGraus = input.nextDouble();

    double anguloRad = anguloGraus * (pi/180);

    System.out.printf("O ângulo de %.1fº equivale a %.4frad\n", anguloGraus, anguloRad);

    input.close();
}