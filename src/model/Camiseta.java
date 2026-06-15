package model;

import enums.TipoTecido;
import enums.Tamanho;

public class Camiseta extends Roupa {

    private boolean ehMangaLonga;
    private boolean possuiEstampa;

    public Camiseta(String nome, double precoBase, String cor,
                    TipoTecido tipoTecido, Tamanho tamanho,
                    boolean ehMangaLonga, boolean possuiEstampa) {
        super(nome, precoBase, cor, tipoTecido, tamanho);
        this.ehMangaLonga  = ehMangaLonga;
        this.possuiEstampa = possuiEstampa;
    }

    @Override
    public void vestir() {
        String manga   = ehMangaLonga  ? "manga longa" : "manga curta";
        String estampa = possuiEstampa ? "estampada"   : "lisa";
        System.out.println("Vestindo a camiseta \"" + getNome() + "\" ("
                + manga + ", " + estampa + ") na cor " + getCor() + ".");
    }

    @Override
    public double calcularPreco() {
        double preco = getPrecoBase();
        if (ehMangaLonga)   preco *= 1.20;
        if (possuiEstampa)  preco *= 1.15;
        return preco;
    }

    public double calcularPreco(int qtdPecas) {
        double total = calcularPreco() * qtdPecas;
        if (qtdPecas >= 5) total *= 0.90;
        return total;
    }

    @Override
    public void exibirFicha() {
        super.exibirFicha();
        System.out.println("Manga longa: " + (ehMangaLonga  ? "Sim" : "Não"));
        System.out.println("Estampa    : " + (possuiEstampa ? "Sim" : "Não"));
        System.out.printf ("Preço final: R$ %.2f%n", calcularPreco());
        System.out.println("====================================");
    }

    public boolean isEhMangaLonga()  { return ehMangaLonga; }
    public boolean isPossuiEstampa() { return possuiEstampa; }
}
