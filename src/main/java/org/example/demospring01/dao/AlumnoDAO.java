package org.example.demospring01.dao;

import org.example.demospring01.model.Alumno;
import java.util.List;

public interface AlumnoDAO {
    List<Alumno> listar();
    Alumno buscarPorId(Long id);
    Alumno guardar(Alumno alumno);
    Alumno actualizar(Long id, Alumno alumno);
    void eliminar(Long id);
}
