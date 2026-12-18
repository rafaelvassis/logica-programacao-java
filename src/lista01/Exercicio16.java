// Uma determinada loja de salgados vende a unidade de coxinha por 2.00 reais.
// Porém, esse preço cai para 1.50 em encomendas com mais de 20 unidades.
// Crie um programa em Java que receba a quantidade de coxinhas em uma encomenda
// e imprima o preço total da compra.

public static void main(String[] args) {
    final double VLR_UNIT_COXINHA = 2.0;
    final double VLR_UNIT_PROMOCIONAL_COXINHA = 1.5;
    final int QTDE_MINIMA_PROMO = 20;

    Scanner input = new Scanner(System.in);

    System.out.println("Pedido de coxinhas");

    System.out.print("Informe a quantidade: ");
    int quantidade = input.nextInt();

    double vlrFinal;

    if (quantidade <= QTDE_MINIMA_PROMO) {
        vlrFinal = quantidade * VLR_UNIT_COXINHA;
    } else {
        vlrFinal = quantidade * VLR_UNIT_PROMOCIONAL_COXINHA;
    }

    System.out.printf("Vlr final: R$ %.2f\n", vlrFinal);

    input.close();
}