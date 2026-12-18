// Escreva um programa que leia dois números reais e armazene-os nas variáveis varA e varB.
// Em seguida, troque os valores das duas variáveis de forma que a variável varA passe a
// ter o valor da variável varB e vice-versa.
// Ao final, imprima os valores finais das variáveis.

public static void main(String[] args) {
    Scanner ler = new Scanner(System.in);

    System.out.print("Informe o primeiro valor: ");
    double varA = ler.nextDouble();

    System.out.print("Informe o segundo valor: ");
    double varB = ler.nextDouble();

    System.out.println("\nEfetuando a troca dos valores...");

    double varAux = varA;
    varA = varB;
    varB = varAux;


    System.out.printf("\nO primeiro valor agora é: %.2f\n", varA);
    System.out.printf("/O segundo valor agora é : %.2f\n", varB);

    ler.close();

}