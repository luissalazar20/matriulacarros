package com.example.taller1.controlador;

import com.example.taller1.entity.Matricula;
import com.example.taller1.service.MatriculaService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/matriculas")
public class MatriculaController {

    @Autowired
    private MatriculaService matriculaService;

    @GetMapping
    public String listaMatricula(@RequestParam(name = "buscarMarca", required = false, defaultValue = "") String buscarMarca, Model model) {
        model.addAttribute("matriculas", matriculaService.buscarMatriculaPorMarca(buscarMarca));
        model.addAttribute("buscarMarca", buscarMarca);
        return "pages/listaMatriculas";
    }

    @GetMapping("/formMatricula")
    public String formularioMatricula(Model model) {
        model.addAttribute("matricula", new Matricula());
        return "pages/matriculaForm";
    }

    @PostMapping("/guardar")
    public String guardarMatricula(@Valid @ModelAttribute("matricula") Matricula matricula, BindingResult result) {
        if (result.hasErrors()) {
            return "pages/matriculaForm";
        }
        matriculaService.guardarMatricula(matricula);
        return "redirect:/matriculas";
    }

    @GetMapping("/editarMatricula/{id}")
    public String editarMatricula(@PathVariable Long id, Model model) {
        matriculaService.buscarMatriculaById(id).ifPresent(m -> model.addAttribute("matricula", m));
        return "pages/matriculaForm";
    }

    @GetMapping("/eliminarMatricula/{id}")
    public String eliminarMatricula(@PathVariable Long id) {
        matriculaService.eliminarMatricula(id);
        return "redirect:/matriculas";
    }
}