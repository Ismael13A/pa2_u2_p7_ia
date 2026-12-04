package ec.edu.uce.pa.u2.pedidos.infraestructure.persistence.repository;

import java.util.Optional;

import ec.edu.uce.pa.u2.pedidos.domain.model.Jugador;
import ec.edu.uce.pa.u2.pedidos.domain.repository.JugadorRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;

@ApplicationScoped 
public class JugadorRepositoryImpl implements JugadorRepository{
    @Inject 
    private EntityManager entityManager;

    @Override
    public void create(Jugador jugador) {
         this.entityManager.persist(jugador);
    }

    @Override
    public Jugador read(Integer id) {
         return this.entityManager.find(Jugador.class, id);
   }

    @Override
    public void update(Jugador jugador) {
        this.entityManager.merge(jugador);
    }

    @Override
    public void delete(Integer id) {
          Jugador jugador = this.read(id); 
      this.entityManager.remove(jugador);
    }

    @Override
    public Optional<Jugador> readByNombreNamedNative(String nombre) {
   
        TypedQuery<Jugador> query = this.entityManager.createNamedQuery("Jugador.buscarPorNombreNamedNative", Jugador.class);
        query.setParameter("nombre", nombre);
        Jugador jugador = null;
        if (!query.getResultList().isEmpty()){
            jugador = query.getResultList().get(0);
        }
        return Optional.ofNullable(jugador);
    }

    @Override
    public Optional<Jugador> readByEquipoNamedNative(String equipo) {
        TypedQuery<Jugador> query = this.entityManager.createNamedQuery("Jugador.buscarPorEquipoNamedNative", Jugador.class);
        query.setParameter("equipo", equipo);
        Jugador jugador = null;
        if (!query.getResultList().isEmpty()){
            jugador = query.getResultList().get(0);
        }
        return Optional.ofNullable(jugador);
    }

}

