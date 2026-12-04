package ec.edu.uce.pa.u2;

import java.time.LocalDateTime;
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
import ec.edu.uce.pa.u2.pedidos.domain.model.Jugador;
import ec.edu.uce.pa.u2.pedidos.domain.model.Pedido;
import ec.edu.uce.pa.u2.pedidos.domain.model.VideoJuego;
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
    public static void main(String... args) {
        Quarkus.run(Main.class, args);
    }

    @Override
    public int run(String... args) throws Exception {
        System.out.println("Hello, Quarkus!");

        Pedido pedido = new Pedido();
        pedido.setProducto("producto 2");
        pedido.setPrecio(500.0);
        pedido.setFecha(LocalDateTime.now());
        this.pedidoService.guardar(pedido);
        pedido.setNumero("PED-0001");
        this.pedidoService.actualizar(pedido);
        Optional <Pedido> pedidoByNumer=this.pedidoService.buscarPorNumero("PED-0001");
        if(pedidoByNumer.isPresent()){
            System.out.println("Pedido encotnrado por numero:"+pedidoByNumer.get());

        }else{
               System.out.println("Pedido no encontrado");
        }

        Dispositivo dispositivo = new Dispositivo();
        dispositivo.setModelo("SM-G952");
        dispositivo.setPrecio(200.0);
        this.dispositivoService.guardar(dispositivo);
        Optional <Dispositivo> dispositivoByModelo=this.dispositivoService.buscarPorModelo("SM-G952");
        if(dispositivoByModelo.isPresent()){
            System.out.println("Dispositivo encotnrado por modelo:"+dispositivoByModelo.get()); 
        }else{
               System.out.println("Dispositivo no encontrado");

        }

        Equipo equipo = new Equipo();
        equipo.setNombreEquipo("Equipo A");
        this.equipoService.guardar(equipo);
        Optional<Equipo> equipoByNombre = this.equipoService.buscarPorNombre("Equipo A");
        if(equipoByNombre.isPresent()) {
            System.out.println("Equipo encontrado: " + equipoByNombre.get());
        } else {
            System.out.println("No se encontró equipo");
        }

         Estudiante estudiante = new Estudiante();
        estudiante.setNombre("Juan");
        estudiante.setApellido("Perez");
        this.estudianteService.guardar(estudiante);
        Optional<Estudiante> estudianteByApellido = this.estudianteService.buscarPorApellido("Perez");
        if(estudianteByApellido.isPresent()) {
            System.out.println("Estudiante encontrado: " + estudianteByApellido.get());
        } else {
            System.out.println("No se encontró estudiante");
        }

         Jugador jugador = new Jugador();
        jugador.setNombre("Carlos");
        jugador.setApellido("Gomez");
        this.jugadorService.guardar(jugador);
        Optional<Jugador> jugadorByApellido = this.jugadorService.buscarPorApellido("Gomez");
        if(jugadorByApellido.isPresent()) {
            System.out.println("Jugador encontrado: " + jugadorByApellido.get());
        } else {
            System.out.println("No se encontró jugador");
        }


        VideoJuego videojuego = new VideoJuego();
        videojuego.setNombre("Juego 1");
        videojuego.setPrecio(60.0);
        this.videojuegoService.guardar(videojuego);
        Optional <VideoJuego> videojuegoByNombre=this.videojuegoService.buscarPorNombre("Juego 1");
        if(videojuegoByNombre.isPresent()){
            System.out.println("VideoJuego encotnrado por nombre:"+videojuegoByNombre.get()); 
        }else{
               System.out.println("VideoJuego no encontrado");
        }

        return 0;
 
    }

}
