package app;

import java.util.*;

public abstract class Oracules<integer> {

    private HashMap<integer, Oraculo> oraculos;


    public Oracules() {
        oraculos = new HashMap<>();

    }

    public void cadastrarDica(String descricao,String tema, int codigo, int importancia, int[] usoIA){
        Dica dica = new Dica(descricao, tema, importancia, usoIA[]);
        oraculos.put(codigo, dica);
    }

    public void cadastrarMinitutorial(String url, String tema, int nivelComplexidade, int codigo, int importancia, int[] usoIA){
        MiniTutorial tutorial = new MiniTutorial(url, tema, nivelComplexidade, importancia, usoIA[]);
        oraculos.put(codigo, tutorial);
    }

    public void cadastrarRelato(String depoimento, String nomeAutora, int idadeAutora, String naturalidadeAutora, String tema, int codigo, int importancia, int[] usoIA){

    }

    public String listarOraculo(int codigo){

        return "";
    }

    public String[] listarOraculosPorPopularidade(){

        return new String[0];
    }

    public int importanciaVerificadaOraculo(int codigo){

        return codigo;
    }
}
