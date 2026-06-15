package app;

import model.Camiseta;
import enums.TipoTecido;
import enums.Tamanho;

public class Main {

    public static void main(String[] args) {

        System.out.println("╔══════════════════════════════════════╗");
        System.out.println("║    SISTEMA DE ROUPAS — POO Java      ║");
        System.out.println("╚══════════════════════════════════════╝\n");

        Camiseta camiseta1 = new Camiseta(
                "Camiseta Montanha",
                59.90,
                "Verde",
                TipoTecido.ALGODAO,
                Tamanho.M,
                true,
                true
        );

        Camiseta camiseta2 = new Camiseta(
                "Camiseta Básica",
                39.90,
                "Branco",
                TipoTecido.POLIESTER,
                Tamanho.GG,
                false,
                false
        );

        System.out.println("▶ CAMISETA 1\n");
        camiseta1.vestir();
        System.out.println();
        camiseta1.exibirFicha();
        System.out.println();
        System.out.printf("calcularPreco()         → R$ %.2f (1 unidade)%n", camiseta1.calcularPreco());
        System.out.printf("calcularPreco(5 peças)  → R$ %.2f (com 10%% desconto)%n", camiseta1.calcularPreco(5));
        System.out.println("Medida do busto (enum)  → " + camiseta1.getTamanho().getMedida() + " cm");

        System.out.println();

        System.out.println("▶ CAMISETA 2\n");
        camiseta2.vestir();
        System.out.println();
        camiseta2.exibirFicha();
        System.out.println();
        System.out.printf("calcularPreco()         → R$ %.2f (1 unidade)%n", camiseta2.calcularPreco());
        System.out.printf("calcularPreco(3 peças)  → R$ %.2f (sem desconto de volume)%n", camiseta2.calcularPreco(3));
        System.out.println("Medida do busto (enum)  → " + camiseta2.getTamanho().getMedida() + " cm");

        System.out.println();
        System.out.println("╔══════════════════════════════════════╗");
        System.out.println("║         COMPARAÇÃO ENTRE PEÇAS       ║");
        System.out.println("╚══════════════════════════════════════╝");

        System.out.printf("%-20s → R$ %.2f%n", camiseta1.getNome(), camiseta1.calcularPreco());
        System.out.printf("%-20s → R$ %.2f%n", camiseta2.getNome(), camiseta2.calcularPreco());
        System.out.println();

        if (camiseta1.calcularPreco() > camiseta2.calcularPreco()) {
            System.out.println("✔ A peça mais cara é: " + camiseta1.getNome()
                    + String.format(" (R$ %.2f)", camiseta1.calcularPreco()));
        } else if (camiseta2.calcularPreco() > camiseta1.calcularPreco()) {
            System.out.println("✔ A peça mais cara é: " + camiseta2.getNome()
                    + String.format(" (R$ %.2f)", camiseta2.calcularPreco()));
        } else {
            System.out.println("✔ As duas peças têm o mesmo preço final.");
        }

        System.out.println();
        System.out.println("Comparação de tamanho (enum Tamanho.getMedida()):");
        System.out.printf("  %s → tamanho %s (%d cm)%n",
                camiseta1.getNome(), camiseta1.getTamanho().getSigla(), camiseta1.getTamanho().getMedida());
        System.out.printf("  %s → tamanho %s (%d cm)%n",
                camiseta2.getNome(), camiseta2.getTamanho().getSigla(), camiseta2.getTamanho().getMedida());

        if (camiseta1.getTamanho().getMedida() > camiseta2.getTamanho().getMedida()) {
            System.out.println("✔ A peça maior é: " + camiseta1.getNome());
        } else if (camiseta2.getTamanho().getMedida() > camiseta1.getTamanho().getMedida()) {
            System.out.println("✔ A peça maior é: " + camiseta2.getNome());
        } else {
            System.out.println("✔ As duas peças têm o mesmo tamanho.");
        }

        System.out.println("\n[Fim do programa]");
    }
}
