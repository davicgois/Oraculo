package app;
public class MiniTutorial extends Oracules {
    String URL;
    int complexidade;

    public MiniTutorial(String tema, int codigo, int importancia, int[] usoIA, String URL, int complexidade) {
        super();
        this.URL = URL;
        this.complexidade = complexidade;
    }

    @Override
    public String toString() {
        return "MiniTutorial{}";
    }
}