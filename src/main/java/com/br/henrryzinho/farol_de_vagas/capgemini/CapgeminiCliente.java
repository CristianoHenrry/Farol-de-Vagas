package com.br.henrryzinho.farol_de_vagas.capgemini;

import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

@Component
public class CapgeminiCliente {
    final RestClient restClient;

   public CapgeminiCliente (RestClient.Builder builder){this.restClient = builder.build();}

    public String buscarPaginaVagas(){
     return restClient.get()
             .uri("https://jobs.capgemini.com/viewalljobs/")
             .retrieve()
             .body(String.class);
    }
}
