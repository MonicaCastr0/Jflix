package br.uepa.jflix.utils;

public interface Classificavel {
    int getClassificacao();

    int getClassificacaoIndicativa();

    default String podeAssistir(int idade, String titulo){
        if(idade >= getClassificacaoIndicativa()){
            return titulo+" está liberado para você assistir!";
        } else if (idade < getClassificacaoIndicativa()){
            return titulo+" não está liberado para sua faixa etária! A classificação é: "
                    +getDescricaoClassificacaoIndicativa(getClassificacaoIndicativa());
        } else {
            return "Não foi possível verificar se está disponível para assistir!";
        }
    }

    static String getDescricaoClassificacaoIndicativa(int classificacaoIndicativa) {
        switch (classificacaoIndicativa) {
            case 0:
                return "Classificação Livre";
            case 10:
                return "10 anos";
            case 12:
                return "12 anos";
            case 14:
                return "14 anos";
            case 16:
                return "16 anos";
            case 18:
                return "18 anos";
            default:
                return "Classificação desconhecida";
        }
    }
}
