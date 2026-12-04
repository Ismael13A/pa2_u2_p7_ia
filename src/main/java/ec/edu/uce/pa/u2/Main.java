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
 
 
    public static void main(String[] args) {
        Quarkus.run(Main.class, args);
    }
 
    @Override
    public int run(String... args) throws Exception {
 
        Pedido pedido = new Pedido();
        pedido.setProducto("Laptop");
        pedido.setPrecio(888.8);
        pedido.setFecha(java.time.LocalDateTime.now());
        pedido.setNumero("PDD-001");
        this.pedidoService.guardar(pedido);
 
        Optional<Pedido> pedidoByNymeroNativo = this.pedidoService.buscarPorNumeroNative("PDD-001");
        if(pedidoByNymeroNativo.isPresent()) {
            System.out.println("NATIVE Pedido encontrado: " + pedidoByNymeroNativo.get());
        } else {
            System.out.println("No se encontró pedido");
        }

        Dispositivo dispositivo = new Dispositivo();
        dispositivo.setModelo("SM-G952");
        dispositivo.setPrecio(200.0);
        this.dispositivoService.guardar(dispositivo);

        Optional<Dispositivo> dispositivoByModeloNativo = this.dispositivoService.buscarPorModeloNative("SM-G952");
        if(dispositivoByModeloNativo.isPresent()) { 
            System.out.println("NATIVE Dispositivo encontrado: " + dispositivoByModeloNativo.get());
        } else {
            System.out.println("No se encontró dispositivo");
        }

        Equipo equipo = new Equipo();
        equipo.setNombreEquipo("Equipo A");
        this.equipoService.guardar(equipo);
        Optional<Equipo> equipoByNombreNativo = this.equipoService.buscarPorNombreNative("Equipo A");
        if(equipoByNombreNativo.isPresent()) {
            System.out.println("NATIVE Equipo encontrado: " + equipoByNombreNativo.get());
        } else {
            System.out.println("No se encontró equipo");
        }

        Estudiante estudiante = new Estudiante();
        estudiante.setNombre("Juan");
        estudiante.setApellido("Perez");
        this.estudianteService.guardar(estudiante);
        Optional<Estudiante> estudianteByApellidoNativo = this.estudianteService.buscarPorApellidoNative("Perez");
        if(estudianteByApellidoNativo.isPresent()) {
            System.out.println("NATIVE Estudiante encontrado: " + estudianteByApellidoNativo.get());
        } else {
            System.out.println("No se encontró estudiante");
        }

        Jugador jugador = new Jugador();
        jugador.setNombre("Carlos");
        jugador.setApellido("Gomez");
        this.jugadorService.guardar(jugador);
        Optional<Jugador> jugadorByApellidoNativo = this.jugadorService.buscarPorApellidoNative("Gomez");
        if(jugadorByApellidoNativo.isPresent()) {
            System.out.println("NATIVE Jugador encontrado: " + jugadorByApellidoNativo.get());
        } else {
            System.out.println("No se encontró jugador");
        }

        VideoJuego videojuego = new VideoJuego();
        videojuego.setNombre("FIFA 2024");
        this.videojuegoService.guardar(videojuego);
        Optional<VideoJuego> videojuegoByNombreNativo = this.videojuegoService.buscarPorNombreNative("FIFA 2024");
        if(videojuegoByNombreNativo.isPresent()) {  
            System.out.println("NATIVE VideoJuego encontrado: " + videojuegoByNombreNativo.get());
        } else {
            System.out.println("No se encontró videojuego");
        }


        
        return 0;
 
    }
 
 
}
 
