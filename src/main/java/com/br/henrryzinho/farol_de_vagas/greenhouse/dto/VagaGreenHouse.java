package com.br.henrryzinho.farol_de_vagas.greenhouse.dto;


import com.fasterxml.jackson.annotation.JsonProperty;

public record VagaGreenHouse(String title, Localizacao location, @JsonProperty("absolute_url") String absoluteUrl) {

}
