package ec.edu.uce.pa.u2.pedidos.domain.model;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

@Table(name="auditorias")
@Entity
public class Auditoria {

    @Id
    @SequenceGenerator(name="auditoria_seq", sequenceName="auditoria_seq", allocationSize =1)
    @GeneratedValue(strategy= GenerationType.SEQUENCE, generator = "auditoria_seq")
    @Column(name ="audi_id")
    private Integer id;
    @Column(name = "audi_usuario")
    private String usuario;
    @Column(name ="audi_tiempo_Ejecucion")
    private Long tiempodeEjecucion;
    private String nombreMetodo;
   
    
    public String getUsuario() {
        return usuario;
    }
    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }
    public Long getTiempodeEjecucion() {
        return tiempodeEjecucion;
    }
    public void setTiempodeEjecucion(Long tiempodeEjecucion) {
        this.tiempodeEjecucion = tiempodeEjecucion;
    }
    public String getNombreMetodo() {
        return nombreMetodo;
    }
    public void setNombreMetodo(String nombreMetodo) {
        this.nombreMetodo = nombreMetodo;
    }


}
