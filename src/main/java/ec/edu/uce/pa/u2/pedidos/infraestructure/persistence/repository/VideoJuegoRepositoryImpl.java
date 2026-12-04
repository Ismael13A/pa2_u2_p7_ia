package ec.edu.uce.pa.u2.pedidos.infraestructure.persistence.repository;


import java.util.Optional;

import ec.edu.uce.pa.u2.pedidos.domain.model.VideoJuego;
import ec.edu.uce.pa.u2.pedidos.domain.repository.VideoJuegoRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
@ApplicationScoped 
public class VideoJuegoRepositoryImpl implements VideoJuegoRepository {
        @Inject 
    private EntityManager entityManager;

    
    @Override
    public void create(VideoJuego videojuego) {
        this.entityManager.persist(videojuego);
           }

    @Override
    public VideoJuego read(Integer id) {
          return this.entityManager.find(VideoJuego.class, id);
         }

    @Override
    public void update(VideoJuego videojuego) {
          this.entityManager.merge(videojuego);
      }

    @Override
    public void delete(Integer id) {
        VideoJuego videojeugo = this.read(id); 
      this.entityManager.remove(videojeugo);
  
     }

    @Override
    public Optional<VideoJuego> readByNombreNamedNative(String nombre) {
    TypedQuery<VideoJuego> query = this.entityManager.createNamedQuery("VideoJuego.buscarPorNombreNamedNative", VideoJuego.class);
        query.setParameter("nombre", nombre);
        VideoJuego videojuego = null;
        if (!query.getResultList().isEmpty()){
            videojuego = query.getResultList().get(0);
        }
        return Optional.ofNullable(videojuego); 
    
    
    }

    @Override
    public Optional<VideoJuego> readByGeneroNamedNative(String genero) {
        TypedQuery<VideoJuego> query = this.entityManager.createNamedQuery("VideoJuego.buscarPorGeneroNamedNative", VideoJuego.class);
        query.setParameter("genero", genero);
        VideoJuego videojuego = null;
        if (!query.getResultList().isEmpty()){
            videojuego = query.getResultList().get(0);
        }
        return Optional.ofNullable(videojuego);
  
    }

}
