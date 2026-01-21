package br.uepa.jflix.models;

import br.uepa.jflix.utils.Classificavel;

public class Filme extends Titulo implements Classificavel {
    private String diretor;

    public Filme(String nome, int anoDeLancamento, int classificacaoIndicativa) {
        super(nome, anoDeLancamento, classificacaoIndicativa);
    }

    public String getDiretor() {
        return diretor;
    }

    public void setDiretor(String diretor) {
        this.diretor = diretor;
    }

    @Override
    public int getClassificacao() {
        return (int) mediaNotas()/2;
    }

    @Override
    public String toString(){
        return "Filme: " + super.getNome() + " | Classificação indicativa:" + super.getClassificacaoIndicativa() ;
    }
}
