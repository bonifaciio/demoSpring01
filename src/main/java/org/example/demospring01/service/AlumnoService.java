package org.example.demospring01.service;

import org.example.demospring01.model.Alumno;
import java.util.List;

public interface AlumnoService {
    List<Alumno> listar();
    Alumno buscarPorId(Long id);
    Alumno guardar(Alumno alumno);
    Alumno actualizar(Long id, Alumno alumno);
    void eliminar(Long id);
}
