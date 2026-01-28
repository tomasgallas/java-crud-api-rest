package com.apirest.tomas;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import java.util.TimeZone;

@SpringBootApplication		//decorador por defecto, q nos permite trabajar bajo las reglas de Spring Boot
public class TomasApplication {

	public static void main(String[] args) {		//donde arranca la aplicacion!!
		TimeZone.setDefault(TimeZone.getTimeZone("UTC"));
		SpringApplication.run(TomasApplication.class, args);		//asi se corre una app de Spring dentro de Java
	}
}
