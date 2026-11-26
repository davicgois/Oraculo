package app;
public class Dica extends Oracules {
    private String descricao;

    public Dica(String tema, int codigo, int importancia, int[] usoIA, String descricao) {
        super();
        this.descricao = descricao;

    }

    @Override
    public String toString() {
        return "Dica{" +
                "descricao='" + descricao + '\'' +
                '}';
    }
}