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
        this.pedidoService.guardar(pedido);

        Optional<Pedido> pedidoByNumberNamedNative = this.pedidoService.buscarPorNumeroNamedNative("PDD-001");
        if(pedidoByNumberNamedNative.isPresent()){
            System.out.println("Pedido encontrado numero (Named Native): "+pedidoByNumberNamedNative.get());

        }else{
            System.out.println("Pedido no encontrado");
        }
         Optional<Pedido> pedidoByProductoNamedNative = this.pedidoService.buscarPorProductoNamedNative("Laptop");
        if(pedidoByProductoNamedNative.isPresent()){
            System.out.println("Pedido encontrado producto (Named Native): " + pedidoByProductoNamedNative.get());

        }else{
            System.out.println("Pedido no encontrado");
        }

        Dispositivo dispositivo = new Dispositivo();
        dispositivo.setModelo("SM-G952");
        dispositivo.setMarca("Samsung");
        dispositivo.setPrecio(200.0);
        this.dispositivoService.guardar(dispositivo);
        
        Optional<Dispositivo> dispositivoByMarcaNamedNative = this.dispositivoService.buscarPorMarcaNamedNative("Samsung");
        if(dispositivoByMarcaNamedNative.isPresent()){
            System.out.println("Dispositivo encontrado marca (Named Native): "+dispositivoByMarcaNamedNative.get());
        }else{
            System.out.println("Dispositivo no encontrado");
        }
        Optional<Dispositivo> dispositivoByModeloNamedNative = this.dispositivoService.buscarPorModeloNamedNative("SM-G952");
        if(dispositivoByModeloNamedNative.isPresent()){
            System.out.println("Dispositivo encontrado modelo (Named Native): "+dispositivoByModeloNamedNative.get());
        }else{
            System.out.println("Dispositivo no encontrado");
        }

         Equipo equipo = new Equipo();
        equipo.setNombreEquipo("Equipo A");
        equipo.setCiudad("Quito");
        this.equipoService.guardar(equipo);
        Optional<Equipo> equipoByNombreNamedNative = this.equipoService.buscarPorNombreNamedNative("Equipo A");
        if(equipoByNombreNamedNative.isPresent()){
            System.out.println("Equipo encontrado nombre (Named Native): "+equipoByNombreNamedNative.get());
         }else{
            System.out.println("Equipo no encontrado");
        }
        Optional<Equipo> equipoByCiudadNamedNative = this.equipoService.buscarPorCiudadNamedNative("Quito");
        if(equipoByCiudadNamedNative.isPresent()){
            System.out.println("Equipo encontrado ciudad (Named Native): "+equipoByCiudadNamedNative.get());
         }else{
            System.out.println("Equipo no encontrado");
        }

    
        return 0;
 
    }
 
 
}
 
