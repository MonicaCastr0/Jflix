package br.uepa.jflix.utils;

import br.uepa.jflix.models.Episodio;
import br.uepa.jflix.models.Filme;

public class FiltroRecomendacao {
    public void filtra(Classificavel classificavel){
        if(classificavel.getClassificacao() >= 4){
            System.out.println("Está entre os preferidos da galera no momento!");
        } else if (classificavel.getClassificacao() >=2 ) {
            System.out.println("Bem avaliado no momento!");
        } else {
            System.out.println("Coloque na lista para assistir depois!");
        }
    }

}
