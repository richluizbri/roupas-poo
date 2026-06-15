package enums;

public enum Tamanho {

    PP("PP", 80),
    P("P",  88),
    M("M",  96),
    G("G", 104),
    GG("GG", 112);

    private final String sigla;
    private final int    medidaCm;

    Tamanho(String sigla, int medidaCm) {
        this.sigla    = sigla;
        this.medidaCm = medidaCm;
    }

    public String getSigla() {
        return sigla;
    }

    public int getMedida() {
        return medidaCm;
    }
}
