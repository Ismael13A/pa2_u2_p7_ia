package ec.edu.uce.pa.u2.pedidos.infraestructure.persistence.repository;

import java.util.Optional;

import ec.edu.uce.pa.u2.pedidos.domain.model.Estudiante;
import ec.edu.uce.pa.u2.pedidos.domain.repository.EstudianteRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;

@ApplicationScoped 
public class EstudianteRepositoryImpl implements EstudianteRepository {
    
    @Inject 
    private EntityManager entityManager;

    @Override
    public void create(Estudiante estudiante) {
        this.entityManager.persist(estudiante);
    }

    @Override
    public Estudiante read(Integer id) {
        return this.entityManager.find(Estudiante.class, id);
    }

    @Override
    public void update(Estudiante estudiante) {
        this.entityManager.merge(estudiante);
    }

    @Override
    public void delete(Integer id) {
        Estudiante estudiante = this.read(id);
        this.entityManager.remove(estudiante);
    }

    @Override
    public Optional<Estudiante> readByNombreNamedNative(String nombre) {
        TypedQuery<Estudiante> query = this.entityManager.createNamedQuery("Estudiante.buscarPorNombreNamedNative", Estudiante.class);
        query.setParameter("nombre", nombre);
        Estudiante estudiante = null;
        if (!query.getResultList().isEmpty()){
            estudiante = query.getResultList().get(0);
        }
        return Optional.ofNullable(estudiante);
    }

    @Override
    public Optional<Estudiante> readByCarreraNamedNative(String carrera) {
        TypedQuery<Estudiante> query = this.entityManager.createNamedQuery("Estudiante.buscarPorCarreraNamedNative", Estudiante.class);
        query.setParameter("carrera", carrera);
        Estudiante estudiante = null;
        if (!query.getResultList().isEmpty()){
            estudiante = query.getResultList().get(0);
        }
        return Optional.ofNullable(estudiante);
    }

}
