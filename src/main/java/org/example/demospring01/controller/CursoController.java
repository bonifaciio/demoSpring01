package org.example.demospring01.controller;

import org.example.demospring01.model.Curso;
import org.example.demospring01.service.CursoService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/cursos")
public class CursoController {

    private final CursoService cursoService;

    public CursoController(CursoService cursoService) {
        this.cursoService = cursoService;
    }

    @GetMapping
    public List<Curso> listar() {
        return cursoService.listar();
    }

    @GetMapping("/{id}")
    public Curso obtener(@PathVariable Long id) {
        return cursoService.obtener(id);
    }

    @PostMapping
    public void crear(@RequestBody Curso curso) {
        cursoService.crear(curso);
    }

    @PutMapping("/{id}")
    public void actualizar(@PathVariable Long id, @RequestBody Curso curso) {
        curso.setId(id);
        cursoService.actualizar(curso);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        cursoService.eliminar(id);
    }
}
