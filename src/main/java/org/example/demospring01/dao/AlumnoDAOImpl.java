package org.example.demospring01.dao;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import org.example.demospring01.model.Alumno;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@Transactional
public class AlumnoDAOImpl implements AlumnoDAO {

    @PersistenceContext
    private EntityManager em;

    @Override
    public List<Alumno> listar() {
        return em.createQuery("from Alumno", Alumno.class).getResultList();
    }

    @Override
    public Alumno buscarPorId(Long id) {
        return em.find(Alumno.class, id);
    }

    @Override
    public Alumno guardar(Alumno alumno) {
        em.persist(alumno);
        return alumno;
    }

    @Override
    public Alumno actualizar(Long id, Alumno data) {
        Alumno db = em.find(Alumno.class, id);
        if (db == null) return null;
        db.setNombre(data.getNombre());
        db.setApellido(data.getApellido());
        db.setEmail(data.getEmail());
        db.setCodigo(data.getCodigo());
        db.setCiclo(data.getCiclo());
        db.setActivo(data.getActivo());
        return em.merge(db);
    }

    @Override
    public void eliminar(Long id) {
        Alumno a = em.find(Alumno.class, id);
        if (a != null) em.remove(a);
    }
}
