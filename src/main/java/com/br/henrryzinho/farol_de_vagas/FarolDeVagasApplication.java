package com.br.henrryzinho.farol_de_vagas;

import com.br.henrryzinho.farol_de_vagas.greenhouse.GreenhouseCliente;
import com.br.henrryzinho.farol_de_vagas.greenhouse.dto.RespostaVagasGreenhouse;
import com.br.henrryzinho.farol_de_vagas.greenhouse.dto.VagaGreenHouse;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class FarolDeVagasApplication implements CommandLineRunner {

    static void main(String[] args) {
        SpringApplication.run(FarolDeVagasApplication.class, args);
    }

    private GreenhouseCliente greenhouseCliente;

    public FarolDeVagasApplication(GreenhouseCliente greenhouseCliente) {
        this.greenhouseCliente = greenhouseCliente;

    }

    @Override
    public void run(String... args) throws Exception {
        RespostaVagasGreenhouse resposta = greenhouseCliente.buscarVagas("anthropic");

        for (VagaGreenHouse vaga : resposta.jobs()) {

            boolean vagaJuniorOuPleno = vaga.title() != null && (
                    vaga.title().toLowerCase().contains("pleno") ||
                            vaga.title().toLowerCase().contains("junior")
            );

            if (vaga.location().name().contains("Brasil")
                    || vaga.location().name().contains("Brazil")) {

                System.out.println(vaga.title());
                System.out.println(vaga.location().name());
                System.out.println(vaga.absoluteUrl());

            }

        }
    }

}
