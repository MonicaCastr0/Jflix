package br.uepa.jflix.models;

import br.uepa.jflix.exceptions.ErrorDeConversaoException;
import com.google.gson.annotations.SerializedName;

public class Titulo {
    private String nome;
    private int anoDeLancamento;
    private boolean incluidoNoPlano;
    private double nota;
    private int avaliacao;
    private int qtdDeAvaliacoes;
    private String sinopse;
    private int duracaoEmMinutos;
    private double somaNotasAvaliacao;
    private int classificacaoIndicativa;

    public Titulo(String nome, int anoDeLancamento, int classificacaoIndicativa) {
        this.nome = nome;
        this.anoDeLancamento = anoDeLancamento;
        this.classificacaoIndicativa = classificacaoIndicativa;
    }

    public Titulo(TituloOmdb tituloOmdb) throws ErrorDeConversaoException {
        this.nome = tituloOmdb.title();
        if(tituloOmdb.year().length() > 4 ){
            throw new ErrorDeConversaoException("Ocorreu um erro durante a conversão do ano ");
        }
        this.anoDeLancamento = Integer.parseInt(tituloOmdb.year());
        this.duracaoEmMinutos = Integer.parseInt(tituloOmdb.runtime().substring(0,3));

    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setAnoDeLancamento(int anoDeLancamento) {
        this.anoDeLancamento = anoDeLancamento;
    }

    public void setNota(double nota) {
        this.nota = nota;
    }

    public void setSinopse(String sinopse) {
        this.sinopse = sinopse;
    }

    public void setDuracaoEmMinutos(int duracaoEmMinutos) {
        this.duracaoEmMinutos = duracaoEmMinutos;
    }

    public void setClassificacaoIndicativa(int classificacaoIndicativa) {
        this.classificacaoIndicativa = classificacaoIndicativa;
    }

    public String getNome() {
        return nome;
    }

    public int getAnoDeLancamento() {
        return anoDeLancamento;
    }

    public boolean isIncluidoNoPlano() {
        return incluidoNoPlano;
    }

    public String getSinopse() {
        return sinopse;
    }

    public int getDuracaoEmMinutos() {
        return duracaoEmMinutos;
    }

    public double getNota() {
        return nota;
    }

    public int getQtdDeAvaliacoes() {
        return qtdDeAvaliacoes;
    }

    public double getSomaNotasAvaliacao() {
        return somaNotasAvaliacao;
    }

    public int getAvaliacao() {
        return avaliacao;
    }

    public int getClassificacaoIndicativa() {
        return classificacaoIndicativa;
    }

    public void exibeFichaTecnica(){
        System.out.println("Nome do título: " + nome);
        System.out.println("Ano de lançamento: " + anoDeLancamento);
        System.out.println("Sinopse: " + sinopse);
    }

    public void avalia(double notaDoFilme){
        somaNotasAvaliacao += notaDoFilme;
        qtdDeAvaliacoes++;
    }

    public double mediaNotas(){
        return somaNotasAvaliacao/qtdDeAvaliacoes;
    }

    @Override
    public String toString(){
        return "Filme: " + nome + " | Ano de lançamento: " + anoDeLancamento + "| Duração em minutos: " + duracaoEmMinutos;
    }
}
