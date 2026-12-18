// Dados os pontos (x0, y0) e (x1, y1), a interpolação linear é a linha entre os dois pontos.
// Assim, para um valor x no intervalo [x0 x1], o valor y é dado por:
// y = y(inicial) + ( y(final) - y(inicial) ) * ( (x - x(inicial) / (x(final) - x(inicial) )
// Faça programa em Java que leia os limites inferiores e superiores de dois intervalos, um valor interno
// ao segundo intervalo e calcule o valor interpolado.

public static void main(String[] args) {
    Scanner input = new Scanner(System.in);

    System.out.print("Informe x0 (limite inferior de X): ");
    double x0 = input.nextDouble();

    System.out.print("Informe x1 (limite superior de X): ");
    double x1 = input.nextDouble();

    System.out.print("Informe y0 (limite inferior de Y): ");
    double y0 = input.nextDouble();

    System.out.print("Informe y1 (limite superior de Y): ");
    double y1 = input.nextDouble();

    System.out.print("Informe o valor de x (entre x0 e x1): ");
    double x = input.nextDouble();

    double y = y0 + (y1 - y0) * ((x - x0) / (x1 - x0));

    System.out.printf("O valor interpolado (y) é: %.2f%n", y);

    input.close();

}

