package app;
public class Relato extends Oracules {
    String depoimento;
    String autora;
    int idadeAutora;
    String naturalidadeAutora;


    public Relato(String tema, int codigo, int importancia, int[] usoIA, String depoimento, String autora, int idadeAutora, String naturalidadeAutora) {
        super();
        this.depoimento = depoimento;
        this.autora = autora;
        this.idadeAutora = idadeAutora;
        this.naturalidadeAutora = naturalidadeAutora;
    }



    @Override
    public String toString() {
        return "Relato{" +
                "depoimento='" + depoimento + '\'' +
                ", autora='" + autora + '\'' +
                ", idadeAutora=" + idadeAutora +
                ", naturalidadeAutora='" + naturalidadeAutora + '\'' +
                '}';
    }
}