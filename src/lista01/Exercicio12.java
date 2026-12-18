// O dono de uma pequena loja de roupas permite que o cliente pague por seu produto em parcelas
// mensais a uma determinada taxa de juros compostos. Com o intuito de apresentar imediatamente
// ao cliente seu gasto total, o dono busca uma ferramenta que automatize o cálculo desse gasto.
// Para ajudá-lo, crie um programa em Java que receba os seguintes dados sobre uma determinada compra:
// capital inicial, taxa de juros e tempo de pagamento (em meses).
// E, então, imprima o valor do montante dessa compra.

public static void main(String[] args) {
    Scanner input = new Scanner(System.in);

    System.out.print("Informe o capital inicial: ");
    double capitalInicial = input.nextDouble();

    System.out.print("Informe a taxa de juros mensal (%): ");
    double txJuros = input.nextDouble() / 100;

    System.out.print("Informe o tempo (em meses): ");
    int meses = input.nextInt();

    System.out.println("\nCalculando montante...");

    double montante = capitalInicial * Math.pow((1 + txJuros),meses);

    System.out.printf("Montante: R$ %.2f%n", montante);

    input.close();
}
