package ec.edu.uce.pa.u2.pedidos.infraestructure.persistence.repository;
import java.util.Optional;

import ec.edu.uce.pa.u2.pedidos.domain.model.Dispositivo;
import ec.edu.uce.pa.u2.pedidos.domain.repository.DispositivoRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;

@ApplicationScoped 
public class DispositivoRepositoryImpl implements DispositivoRepository {
    
    @Inject 
    private EntityManager entityManager;

    @Override
    public void create(Dispositivo dispositivo) {
         this.entityManager.persist(dispositivo);
         }

    @Override
    public Dispositivo read(Integer id) {
          return this.entityManager.find(Dispositivo.class, id);
       }

    @Override
    public void update(Dispositivo dispositivo) {
          this.entityManager.merge(dispositivo);
      }

    @Override
    public void delete(Integer id) {
        Dispositivo dispositivo = this.read(id);
        this.entityManager.remove(dispositivo);
         
       }

    @Override
    public Optional<Dispositivo> readByMarcaNamedNative(String marca) {
        TypedQuery<Dispositivo> query = this.entityManager.createNamedQuery("Dispositivo.buscarPorMarcaNamedNative", Dispositivo.class);
        query.setParameter("marca", marca);
        Dispositivo dispositivo = null;
        if (!query.getResultList().isEmpty()){
            dispositivo = query.getResultList().get(0);
        }
        return Optional.ofNullable(dispositivo);
  
  
    }

    @Override
    public Optional<Dispositivo> readByModeloNamedNative(String modelo) {
        TypedQuery<Dispositivo> query = this.entityManager.createNamedQuery("Dispositivo.buscarPorModeloNamedNative", Dispositivo.class);
        query.setParameter("modelo", modelo);
        Dispositivo dispositivo = null;
        if (!query.getResultList().isEmpty()){
            dispositivo = query.getResultList().get(0);
        }
        return Optional.ofNullable(dispositivo);
    }

}
