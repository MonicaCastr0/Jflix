package br.uepa.jflix.Main;

import br.uepa.jflix.models.Episodio;
import br.uepa.jflix.models.Pessoa;
import br.uepa.jflix.utils.CalculadoraDeTempo;
import br.uepa.jflix.models.Filme;
import br.uepa.jflix.models.Serie;
import br.uepa.jflix.utils.FiltroRecomendacao;

import java.time.LocalDate;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        // Instância de um filme
        Filme meuFilme = new Filme("Gladiador", 2000, 14);
       // meuFilme.setNome("Gladiador");
        //meuFilme.setAnoDeLancamento(2000);
        meuFilme.setDuracaoEmMinutos(240);
        meuFilme.setSinopse("""
                O general que virou escravo...
                O escravo que virou Gladiador...
                Gladiador que desafiou o império.
                """);

        meuFilme.exibeFichaTecnica();
        meuFilme.avalia(3.2);
        meuFilme.avalia(10);
        meuFilme.avalia(6);
       // meuFilme.setClassificacaoIndicativa(14);

        System.out.println(meuFilme.getSomaNotasAvaliacao());
        System.out.println(meuFilme.getQtdDeAvaliacoes());
        System.out.println(meuFilme.mediaNotas());

        // Instância de outro filme
        Filme meuFilme2 = new Filme("Up", 2010, 0 );
        //meuFilme2.setNome("Up");
        meuFilme2.setAnoDeLancamento(2010);
        meuFilme2.setDuracaoEmMinutos(120);
        //meuFilme2.setClassificacaoIndicativa(0);

        // Instância de uma série
        Serie serie1 = new Serie("Game of Thrones", 2011, 18);
        //serie1.setNome("Game of Thrones");
        //serie1.setAnoDeLancamento(2011);
        serie1.setTemporadas(8);
        serie1.setMinutosPorEpisodio(45);
        serie1.setEpisodiosPorTemporada(10);
        //serie1.setClassificacaoIndicativa(18);
        System.out.println("A série "+serie1.getNome()+" tem a classificação indicativa para "+serie1.getClassificacaoIndicativa()+" anos!");

        // Instância do 3 filme
        var meuFilme3 = new Filme("A noiva cadáver",  2005,0);
        //meuFilme3.setNome("A noiva cadáver");
        //meuFilme3.setAnoDeLancamento(2005);
        meuFilme3.setDuracaoEmMinutos(77);
        //meuFilme3.setClassificacaoIndicativa(0);

        System.out.println("Nome da série: " + serie1.getNome());
        System.out.println("Ano de lançamento da série: " + serie1.getAnoDeLancamento());
        System.out.println("Duração em minutos: " + serie1.getDuracaoEmMinutos());
        System.out.println("Quantidade de temporadas: " + serie1.getTemporadas());
        System.out.println("Cada episódio tem "+ serie1.getMinutosPorEpisodio()+ " minutos de duração");
        System.out.println("Cada temporada tem "+serie1.getEpisodiosPorTemporada()+ " episódios!");

        CalculadoraDeTempo calc = new CalculadoraDeTempo();
        calc.inclui(meuFilme);
        calc.inclui(meuFilme2);
        calc.inclui(serie1);
        System.out.println("O tempo total para essa maratona é: "+calc.getTempoTotal());

        // Criando um objeto Episodio
        Episodio episodio = new Episodio();
        episodio.setNome("Casamento Vermelho");
        episodio.setNumero(10);
        episodio.setSerie(serie1);
        episodio.setTotalVisualizacoes(5897);
        episodio.setClassificacaoIndicativa(18);

        // Filtrando pela classificação
        FiltroRecomendacao filtro = new FiltroRecomendacao();
        filtro.filtra(meuFilme);
        filtro.filtra(episodio);

        // Criando um objeto/instância Pessoa
        Pessoa pessoa1 = new Pessoa();
        pessoa1.setNome("Paulo");
        pessoa1.setEndereco("Rua Dois Irmãos nº 3");
        pessoa1.setSexo('M');
        pessoa1.setDataNascimento(LocalDate.of(2010, 2,7));
        int idade = pessoa1.calcularIdade();

        System.out.println(pessoa1.getNome());
        System.out.println(pessoa1.getSexo());
        System.out.println(pessoa1.getEndereco());
        System.out.println(pessoa1.getDataNascimento());
        System.out.println(idade);

        System.out.println(meuFilme.podeAssistir(idade, meuFilme.getNome()));
        System.out.println(meuFilme2.podeAssistir(idade, meuFilme2.getNome()));
        System.out.println(episodio.podeAssistir(idade, episodio.getNome()));

        ArrayList<Filme> listaFilme = new ArrayList<>();
        listaFilme.add(meuFilme);
        listaFilme.add(meuFilme2);
        listaFilme.add(meuFilme3);
        System.out.println( listaFilme.size());
        System.out.println(" O primeiro é: " + listaFilme.getFirst().getNome());

         System.out.println("Lista de filme: " + listaFilme );




    }
}
