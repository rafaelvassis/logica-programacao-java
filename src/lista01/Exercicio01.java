// Leia uma velocidade em km/h (quilômetros por hora) e apresente convertida em m/s (metros por segundo).
// A fórmula de conversão é M = K/3.6, sendo K a velocidade em km/h e M em m/s.

public static void main(String[] args) {
    Scanner ler = new Scanner(System.in);

    System.out.print("Digite a velocidade em Km/h: ");
    double velKm = ler.nextDouble();

    double velMetros = velKm / 3.6;

    System.out.printf("%.2f km/h equivalem a %.2f m/s%n", velKm, velMetros);

    ler.close();
}