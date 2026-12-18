package com.pokeapi.com.mx.Model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreProperties(ignoreUnknown = true)
public class Sprites {
	
	@JsonProperty("front_default")
	private String frontDefault;
	
	@JsonProperty("fron_shiny")
	private String frontShiny;
	
	public Sprites() {
		
	}
	
	public String getFrontDefault() {
		return frontDefault;
	}
	
	public void setFrontDefault(String frontDefault) {
		this.frontDefault = frontDefault;
	}
	
	public String getFrontShiny() {
		return frontShiny;
	}
	
	public void setFrontShiny(String frontShiny) {
		this.frontShiny = frontShiny;
	}
	
	

}
