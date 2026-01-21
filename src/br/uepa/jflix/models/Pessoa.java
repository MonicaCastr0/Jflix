package br.uepa.jflix.models;

import java.time.LocalDate;
import java.time.Period;
import java.util.Date;

public class Pessoa {
    private String nome;
    private LocalDate dataNascimento;
    private String endereco;
    private char sexo;

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEndereco() {
        return endereco;
    }

    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }

    public char getSexo() {
        return sexo;
    }

    public void setSexo(char sexo) {
        this.sexo = sexo;
    }

    public LocalDate getDataNascimento() {
        return dataNascimento;
    }

    public void setDataNascimento(LocalDate dataNascimento) {
        this.dataNascimento = dataNascimento;
    }

    public int calcularIdade(){
        LocalDate dataAtual = LocalDate.now();
        Period intervaloData = Period.between(dataNascimento, dataAtual);
        int idade = intervaloData.getYears();
        return idade;
    }

}
