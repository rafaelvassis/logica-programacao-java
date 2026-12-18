// Um triângulo é um polígono de três lados, sendo que cada lado é menor que a soma dos outros dois lados.
// Assim, para que um triângulo seja válido, é necessário que o comprimento de seus lados a, b e c obedeçam
// à seguinte regra: a < |b + c|, b < |a + c| e c < |a + b|.
// Escreva um programa Java que leia os três lados de um triângulo e verifique se tais valores realmente
// formam um triângulo. Caso negativo, imprima mensagem na tela sobre a conclusão do teste.

public static void main(String[] args) {
    Scanner input = new Scanner(System.in);

    System.out.println("Informe o valor dos lados do triangulo ABC");

    System.out.print("Lado A: ");
    double ladoA = input.nextDouble();

    System.out.print("Lado B: ");
    double ladoB = input.nextDouble();

    System.out.print("Lado C: ");
    double ladoC = input.nextDouble();

    boolean ladosPositivos = ladoA > 0 && ladoB > 0 && ladoC > 0;
    boolean testeTriangulo = ladosPositivos
            && ladoA < Math.abs(ladoB + ladoC)
            && ladoB < Math.abs(ladoA + ladoC)
            && ladoC < Math.abs(ladoA + ladoB);

    if (testeTriangulo) {
        System.out.println("Triangulo válido");
    } else {
        System.out.println("Triangulo inválido");
    }

    input.close();

}