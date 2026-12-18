package com.pokeapi.com.mx.Model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreProperties(ignoreUnknown =true)
public class StatSlot {
	@JsonProperty("base_stat")
	private int baseStat;
	
	private StatInfo stat;
	
	public StatSlot() {
		
	}
	
	public int getBasesStat() {
		return baseStat;
	}
	
	public StatInfo getStat() {
		return stat;
	}
	
	public void setStat(StatInfo stat) {
		this.stat = stat;
	}
	
}
