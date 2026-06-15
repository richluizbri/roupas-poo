package model;

import enums.TipoTecido;
import enums.Tamanho;

public abstract class Roupa {

    private String     nome;
    private double     precoBase;
    private String     cor;
    private TipoTecido tipoTecido;
    private Tamanho    tamanho;

    public Roupa(String nome, double precoBase, String cor,
                 TipoTecido tipoTecido, Tamanho tamanho) {
        this.nome       = nome;
        this.precoBase  = precoBase;
        this.cor        = cor;
        this.tipoTecido = tipoTecido;
        this.tamanho    = tamanho;
    }

    public abstract void vestir();

    public double calcularPreco() {
        return precoBase;
    }

    public void exibirFicha() {
        System.out.println("========== FICHA DA PEÇA ==========");
        System.out.println("Nome       : " + nome);
        System.out.println("Cor        : " + cor);
        System.out.println("Tecido     : " + tipoTecido);
        System.out.println("Tamanho    : " + tamanho.getSigla()
                           + " (" + tamanho.getMedida() + " cm)");
        System.out.printf ("Preço base : R$ %.2f%n", precoBase);
    }

    public String getNome()           { return nome; }
    public double getPrecoBase()      { return precoBase; }
    public String getCor()            { return cor; }
    public TipoTecido getTipoTecido() { return tipoTecido; }
    public Tamanho getTamanho()       { return tamanho; }

    public void setCor(String cor)          { this.cor = cor; }
    public void setPrecoBase(double preco)  { this.precoBase = preco; }
}
