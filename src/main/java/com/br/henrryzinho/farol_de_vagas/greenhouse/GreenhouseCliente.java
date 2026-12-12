package com.br.henrryzinho.farol_de_vagas.greenhouse;

import com.br.henrryzinho.farol_de_vagas.greenhouse.dto.RespostaVagasGreenhouse;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

@Component
public class GreenhouseCliente {
  final RestClient restClient;

    public GreenhouseCliente(RestClient.Builder builder){
       this.restClient = builder.build();
    }

    public RespostaVagasGreenhouse buscarVagas(String boardToken){
           return restClient.get()
                   .uri("https://boards-api.greenhouse.io/v1/boards/{boardToken}/jobs", boardToken)
                   .retrieve()
                   .body(RespostaVagasGreenhouse.class);
    }
}

