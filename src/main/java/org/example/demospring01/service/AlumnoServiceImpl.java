package org.example.demospring01.service;

import org.example.demospring01.dao.AlumnoDAO;   // OJO: Dao con D mayúscula
import org.example.demospring01.model.Alumno;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AlumnoServiceImpl implements AlumnoService {

    private final AlumnoDAO dao;

    public AlumnoServiceImpl(AlumnoDAO dao) {
        this.dao = dao;
    }

    @Override public List<Alumno> listar() { return dao.listar(); }
    @Override public Alumno buscarPorId(Long id) { return dao.buscarPorId(id); }
    @Override public Alumno guardar(Alumno alumno) { return dao.guardar(alumno); }
    @Override public Alumno actualizar(Long id, Alumno alumno) { return dao.actualizar(id, alumno); }
    @Override public void eliminar(Long id) { dao.eliminar(id); }
}
