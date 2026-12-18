// Um aluno de física do ensino médio estava aprendendo sobre o cálculo de pressão de gases,
// quando teve a ideia de facilitar sua vida através da programação. Para ajudá-lo, crie um programa
// em Java que receba os seguintes dados sobre um determinado gás: volume, número de mols e
// temperatura (em kelvin). E, então, imprima o valor da pressão desse gás.

public static void main(String[] args) {
    final double CONSTANTE_R = 0.082;
    Scanner input = new Scanner(System.in);

    System.out.print("Digite o volume do gás: ");
    double volume = input.nextDouble();

    System.out.print("Digite o número de mols: ");
    double numMol = input.nextDouble();

    System.out.print("Digite a temperatura (em Kelvin): ");
    double temp = input.nextDouble();

    System.out.println("\nCalculando a pressão...");

    double pressao = (numMol * CONSTANTE_R * temp) / volume;

    System.out.printf("Pressão: %.2f\n", pressao);

    input.close();
}