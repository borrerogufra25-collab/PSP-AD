package com.salesianos.dam.ejemploseguridad;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Controlador {


  @GetMapping("/publico")
  public String holaPublico() {
    return "Hola publico";
  }


  @GetMapping("/usuario")
  public String holaUsuario() {
    return "Hola Usuario";
  }

  @GetMapping("/admin")
  public String holaAdmin() {
    return "Hola Admin";
  }


}
