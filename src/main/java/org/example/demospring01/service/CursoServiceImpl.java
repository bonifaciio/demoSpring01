package org.example.demospring01.service;

import org.example.demospring01.model.Curso;
import org.example.demospring01.dao.CursoRepository; // <-- tu repo está en dao
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class CursoServiceImpl implements CursoService {

    private final CursoRepository repo;

    public CursoServiceImpl(CursoRepository repo) {
        this.repo = repo;
    }

    @Override @Transactional(readOnly = true)
    public List<Curso> listar() {
        return repo.findAll();
    }

    @Override @Transactional(readOnly = true)
    public Curso obtener(Long id) {
        return repo.findById(id).orElseThrow(() -> new RuntimeException("Curso no encontrado"));
    }

    @Override @Transactional
    public void crear(Curso curso) {
        repo.save(curso);
    }

    @Override @Transactional
    public void actualizar(Curso curso) {
        if (curso.getId() == null || !repo.existsById(curso.getId())) {
            throw new RuntimeException("Curso no existe");
        }
        repo.save(curso);
    }

    @Override @Transactional
    public void eliminar(Long id) {
        repo.deleteById(id);
    }
}
