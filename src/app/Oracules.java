package app;

public abstract class Oracules {

    private final String tema;
    protected final int codigo;
    protected final int importancia;
    protected final int[] usoIA;
    protected int popularidade;


    public Oracules(String tema, int codigo, int importancia, int[] usoIA) {

        if (tema == null || tema.isBlank()) {throw new IllegalArgumentException("tema invalido");}

        if (codigo < 0) {throw new IllegalArgumentException("codigo invalido");}

        if (importancia < 0 || importancia > 10) {throw new IllegalArgumentException("importancia invalida");}

        this.tema = tema;
        this.codigo = codigo;
        this.importancia = importancia;
        this.usoIA = usoIA;
        this.popularidade = 0;
    }



    public static void validarUsoIA(int[] usoIA) {


    }
}
