// Escreva um programa que leia a quantidade de eleitores de um município, o número de votos
// brancos, nulos e válidos. Calcule e imprima o percentual de votos brancos, nulos e válidos.

public static void main(String[] args) {
    Scanner ler = new Scanner(System.in);

    System.out.print("Informe a quantidade de eleitores: ");
    int qtdeEleitores = ler.nextInt();

    System.out.print("Informe a quantidade de votos em branco: ");
    int votosBrancos = ler.nextInt();

    System.out.print("Informe a quantidade de votos Nulos: ");
    int votosNulos = ler.nextInt();

    System.out.print("Informe a quantidade de votos Válidos: ");
    int votosValidos = ler.nextInt();

    double percentualBrancos = ((double) votosBrancos / qtdeEleitores) * 100;
    double percentualNulos = ((double) votosNulos / qtdeEleitores) * 100;
    double percentualValidos = ((double) votosValidos / qtdeEleitores) * 100;

    System.out.printf("%n%% votos válidos: %.2f%% %n", percentualValidos);
    System.out.printf("%% votos em branco: %.2f%% %n", percentualBrancos);
    System.out.printf("%% votos nulos: %.2f%% %n", percentualNulos);

    ler.close();

}