package com.universidad.cursos.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class VistaController {
    @GetMapping({"/consulta_estudiantes", "/"})
    public String mostrarVista() {
        return "consulta_estudiantes";
    }
}
