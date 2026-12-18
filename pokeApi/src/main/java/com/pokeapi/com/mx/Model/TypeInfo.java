package com.pokeapi.com.mx.Model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public class TypeInfo {
	private String name;
	
	public TypeInfo() {
		
	}
	
	public String getName() {
		return  name;
	}
	
	public void setname(String name) {
		this.name = name;
	}
	
	
}
