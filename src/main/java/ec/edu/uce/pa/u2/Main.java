package ec.edu.uce.pa.u2;
 
import java.util.Optional;

import ec.edu.uce.pa.u2.pedidos.application.DispositivoService;
import ec.edu.uce.pa.u2.pedidos.application.EquipoService;
import ec.edu.uce.pa.u2.pedidos.application.EstudianteService;
import ec.edu.uce.pa.u2.pedidos.application.JugadorService;
import ec.edu.uce.pa.u2.pedidos.application.PedidoService;
import ec.edu.uce.pa.u2.pedidos.application.VideoJuegoService;
import ec.edu.uce.pa.u2.pedidos.domain.model.Dispositivo;
import ec.edu.uce.pa.u2.pedidos.domain.model.Equipo;
import ec.edu.uce.pa.u2.pedidos.domain.model.Estudiante;
import ec.edu.uce.pa.u2.pedidos.domain.model.Pedido;

import java.time.LocalDateTime;
import java.util.List;
 

import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;
   
 
@QuarkusMain
public class Main implements QuarkusApplication {
 
    @Inject
    private PedidoService pedidoService;
    @Inject 
    private DispositivoService dispositivoService;
    @Inject 
    private EquipoService equipoService;
    @Inject
    private EstudianteService estudianteService;
    @Inject 
    private JugadorService jugadorService; 
    @Inject 
    private VideoJuegoService videojuegoService;
 
 
    public static void main(String[] args) {
        Quarkus.run(Main.class, args);
    }
 
    @Override
    public int run(String... args) throws Exception {
        
        Pedido pedido = new Pedido();
        pedido.setNumero("PDD-001");
        pedido.setPrecio(800.0);
        pedido.setFecha(LocalDateTime.now());
        pedido.setProducto("Laptop");

        Optional<Pedido> pedidoByNumberNamed = this.pedidoService.buscarPorNumeroNamed("PDD-001");
        if(pedidoByNumberNamed.isPresent()){
            System.out.println("Pedido encotnrado NAMEDQUERY");

        }else{
            System.out.println("Pedido no encotnrado NAMEDQUERY");
        }

         Optional<Pedido> pedidoByProductoNamed = this.pedidoService.buscarPorProductoNamed("Laptop");
        if(pedidoByProductoNamed.isPresent()){
            System.out.println("Pedido encotnrado NAMEDQUERY");

        }else{
            System.out.println("Pedido no encotnrado NAMEDQUERY");
        }

        Dispositivo dispositivo = new Dispositivo();
        dispositivo.setModelo("SM-G952");
        dispositivo.setMarca("Samsung");
        dispositivo.setPrecio(200.0);
        this.dispositivoService.guardar(dispositivo);
        Optional<Dispositivo> dispositivoByModeloNamed = this.dispositivoService.buscarPorModeloNamed("SM-G952");
        if(dispositivoByModeloNamed.isPresent()){
            System.out.println("Dispositivo encotnrado NAMEDQUERY");   
        
        }else{
            System.out.println("Dispositivo no encotnrado NAMEDQUERY");
        }

        Optional<Dispositivo> dispositivoByMarcaNamed = this.dispositivoService.buscarPorMarcaNamed("Samsung");
        if(dispositivoByMarcaNamed.isPresent()){
             System.out.println("Dispositivo encotnrado NAMEDQUERY");   
        
        }else{
            System.out.println("Dispositivo no encotnrado NAMEDQUERY");
        }

        Equipo equipo = new Equipo();
        equipo.setNombreEquipo("Equipo A");
        equipo.setCiudad("Quito");
        this.equipoService.guardar(equipo);
        Optional<Equipo> equipoByNombreNamed = this.equipoService.buscarPorNombreNamed("Equipo A");
        if(equipoByNombreNamed.isPresent()){
            System.out.println("Equipo encotnrado NAMEDQUERY");
        }else{
            System.out.println("Equipo no encotnrado NAMEDQUERY");
        }
        Optional<Equipo> equipoByCiudadNamed = this.equipoService.buscarPorCiudadNamed("Quito");
        if(equipoByCiudadNamed.isPresent()){
                 System.out.println("Equipo encotnrado NAMEDQUERY");
        }else{
            System.out.println("Equipo no encotnrado NAMEDQUERY");
        }

        Estudiante estudiante = new Estudiante();
        estudiante.setNombre("Juan");
        estudiante.setApellido("Perez");
        estudiante.setCarrera("Ingenieria");
        this.estudianteService.guardar(estudiante);
        Optional<Estudiante> estudianteByNombreNamed = this.estudianteService.buscarPorNombreNamed("Juan");
        if(estudianteByNombreNamed.isPresent()){
            System.out.println("Estudiante encotnrado NAMEDQUERY");

        }else{
            System.out.println("Estudiante no encotnrado NAMEDQUERY");
        }
        Optional<Estudiante> estudianteByCarreraNamed = this.estudianteService.buscarPorCarreraNamed("Ingenieria");
        if(estudianteByCarreraNamed.isPresent()){
            System.out.println("Estudiante encotnrado NAMEDQUERY");
            }else{
            System.out.println("Estudiante no encotnrado NAMEDQUERY");
        }



        return 0;
 
    }
 
 
}
 
