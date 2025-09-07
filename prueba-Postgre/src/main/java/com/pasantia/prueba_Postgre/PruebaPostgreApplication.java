package com.pasantia.prueba_Postgre;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import  org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@SpringBootApplication (exclude= {DataSourceAutoConfiguration.class})
public class PruebaPostgreApplication  {

	public static void main(String[] args) {
		SpringApplication.run(PruebaPostgreApplication.class, args);
	}

    @RestController
    class Hola{
        @GetMapping("/hola")
        public String hola(){
            return "Hola como estas";
        }

    }
    @Service
    class HolaServicio{
        public String generarS(){
            return "Hola";
        }
    }




}
