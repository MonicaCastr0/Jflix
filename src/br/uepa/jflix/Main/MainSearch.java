package br.uepa.jflix.Main;


import br.uepa.jflix.exceptions.ErrorDeConversaoException;
import br.uepa.jflix.models.Titulo;
import br.uepa.jflix.models.TituloOmdb;
import com.google.gson.FieldNamingPolicy;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Scanner;

public class MainSearch {
    public static void main(String[] args) throws IOException, InterruptedException {
        Scanner leitura = new Scanner(System.in);
        System.out.println("Informe o nome do titulo:");
        var buscar = leitura.nextLine();

        try {
        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create("https://www.omdbapi.com/?t="+buscar.replace(" ", "+")+"&apikey=999ac096"))
                .build();

        HttpResponse<String> response = client
                .send(request, HttpResponse.BodyHandlers.ofString());
        System.out.println(response.body());

        String resposta = response.body();

        Gson gson = new GsonBuilder().setFieldNamingPolicy(FieldNamingPolicy.UPPER_CAMEL_CASE).create();
        TituloOmdb tituloOmdb = gson.fromJson(resposta, TituloOmdb.class);
            System.out.println("Titulo não convertido ainda");

            Titulo titulo = new Titulo (tituloOmdb);
            System.out.println("Titulo já convertido");
            System.out.println(titulo);
        } catch (NumberFormatException e) {
            System.out.println("Algum problema aconteceu...");
            System.out.println(e.getMessage());
        }catch (IllegalArgumentException e){
            System.out.println("Algum erro aconteceu no parametro da busca");
            System.out.println(e.getMessage());
        }catch (Exception e){
            System.out.println("Algum problema aconteceu, mas eu não sei o que é ");
        } catch (ErrorDeConversaoException e) {
            throw new RuntimeException(e);
        }
        System.out.println("Jflix finalizou corretamente");
    }
}
