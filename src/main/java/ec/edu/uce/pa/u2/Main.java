package ec.edu.uce.pa.u2;

import java.time.LocalDateTime;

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

        //CREATE (insert)
        
        Pedido pedido = new Pedido();
        pedido.setProducto("Televisor");
        pedido.setPrecio(100.0);
        pedido.setFecha(LocalDateTime.now());

        this.pedidoService.guardar(pedido);
        
       //READ (buscar)
       Pedido pedido1 = this.pedidoService.buscarPorId(1);
       System.out.println("Pedido encontrado: " + pedido1);

       pedido.setPrecio(200.0);
       this.pedidoService.actualizar(pedido1);

       Pedido pedido2 = this.pedidoService.buscarPorId(1);
        System.out.println("Pedido Actualizado: " + pedido2);

        Dispositivo dispositivo = new Dispositivo();
        dispositivo.setModelo("SM-G952");
        dispositivo.setPrecio(200.0);
        this.dispositivoService.guardar(dispositivo);
        Dispositivo dispositivo1 = this.dispositivoService.buscarPorId(1);
        System.out.println("Dispositivo encontrado: " + dispositivo1);


        Equipo equipo = new Equipo();
        equipo.setNombreEquipo("Equipo A");
        this.equipoService.guardar(equipo);
        Equipo equipo1 = this.equipoService.buscarPorId(1);
        System.out.println("Equipo encontrado: " + equipo1);

        Estudiante estudiante = new Estudiante();
        estudiante.setNombre("Juan");
        estudiante.setApellido("Perez");
        this.estudianteService.guardar(estudiante);
        Estudiante estudiante1 = this.estudianteService.buscarPorId(1); 
        System.out.println("Estudiante encontrado: " + estudiante1);

        Jugador jugador = new Jugador();
        jugador.setNombre("Carlos");
        jugador.setApellido("Gomez");
        this.jugadorService.guardar(jugador);
        Jugador jugador1 = this.jugadorService.buscarPorId(1);
        System.out.println("Jugador encontrado: " + jugador1);

        VideoJuego videojuego = new VideoJuego();
        videojuego.setNombre("FIFA 2024");
        this.videojuegoService.guardar(videojuego);
        VideoJuego videojuego1 = this.videojuegoService.buscarPorId(1);
        System.out.println("VideoJuego encontrado: " + videojuego1);


        return 0;
    }

}
