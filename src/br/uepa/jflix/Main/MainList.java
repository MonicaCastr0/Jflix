package br.uepa.jflix.Main;

import br.uepa.jflix.models.Filme;
import br.uepa.jflix.models.Serie;
import br.uepa.jflix.models.Titulo;

import java.util.ArrayList;

public class MainList {
    public static void main(String[] args) {
        Filme meuFilme = new Filme("Gladiador", 2000, 14);
        meuFilme.avalia(8);
        Filme meuFilme2 = new Filme("Up", 2010, 0 );
        meuFilme2.avalia(10);
        var meuFilme3 = new Filme("A noiva cadáver",  2005,0);
        meuFilme3.avalia(10);
        Serie serie1 = new Serie("Game of Thrones", 2011, 18);
        serie1.avalia(10);

        ArrayList<Titulo> lista = new ArrayList<>();
        lista.add(meuFilme);
        lista.add(meuFilme2);
        lista.add(meuFilme3);
        lista.add(serie1);
        //faz a mesma coisa que o outro for, porém não leva em conta o tratamento de erro
        // lista.forEach(System.out::println);
        for (Titulo item : lista){
            System.out.println(item.getNome());
            if(item instanceof Filme filme){
                //Filme filme = (Filme) item; (já faz o cash no if
                System.out.println(filme.getClassificacao());


            }
        }
    }
}
