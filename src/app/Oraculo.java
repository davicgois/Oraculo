package app;
public class Oraculo {
    private final String tema;
    private final int codigo;
    private final int importancia;
    private final int[] usoIA;
    private int popularidade;


    public Oraculo(String tema, int codigo, int importancia, int[] usoIA) {

        if (tema == null || tema.isBlank()) {throw new IllegalArgumentException("tema invalido");}

        if (codigo < 0) {throw new IllegalArgumentException("codigo invalido");}

        if (importancia < 0 || importancia > 10) {throw new IllegalArgumentException("importancia invalida");}

        this.tema = tema;
        this.codigo = codigo;
        this.importancia = importancia;
        this.usoIA = new int[4];
        this.popularidade = 0;
    }

    public String getTema() {
        return tema;
    }

    public int getImportancia() {
        return importancia;
    }

    public int getCodigo() {
        return codigo;
    }

    public int getPopularidade() {
        return popularidade;
    }

    public int[] getUsoIA() {
        return usoIA;
    }

    public void setPopularidade(int popularidade) {
        this.popularidade = popularidade;
    }

}
