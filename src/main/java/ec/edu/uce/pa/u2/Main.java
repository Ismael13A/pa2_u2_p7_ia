package ec.edu.uce.pa.u2;
 
import java.util.Optional;

import ec.edu.uce.pa.u2.pedidos.application.PedidoService;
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
 
 
    public static void main(String[] args) {
        Quarkus.run(Main.class, args);
    }
 
    @Override
    public int run(String... args) throws Exception {
        
        /*
        Pedido pedido = new Pedido();
        pedido.setNumero("PDD-001");
        pedido.setPrecio(800.0);
        pedido.setFecha(LocalDateTime.now());
        pedido.setProducto("Laptop");
        this.pedidoService.guardar(pedido);

        Optional<Pedido> pedidoByNumberNamed = this.pedidoService.buscarPorNumeroNamed("PDD-001");
        pedidoByNumberNamed.isPresent();

        Optional<Pedido> pedidoByProductoNamed = this.pedidoService.buscarPorProductoNamed("Laptop");
        pedidoByProductoNamed.isPresent();

        Optional<Pedido> pedidoByNumberNamedNative = this.pedidoService.buscarPorNumeroNamedNative("PDD-001");
        pedidoByNumberNamedNative.isPresent();
        

        Optional<Pedido> pedidoByProductoNamedNative = this.pedidoService.buscarPorProductoNamedNative("Laptop");
        pedidoByProductoNamedNative.isPresent();

        
        Optional<Pedido> pedidoByNumberCriteria = this.pedidoService.buscarPorNumeroCriteria("PDD-001");
        pedidoByNumberCriteria.isPresent();

        List<Pedido> pedidosFiltrados = this.pedidoService.buscarTodosFiltros("PDD-001", "Laptop", 500.0);
        pedidosFiltrados.forEach(System.out::println);

        List<Pedido> pedidosFiltrados1 = this.pedidoService.buscarTodosFiltros(null, null, null);
        pedidosFiltrados1.forEach(System.out::println);

        List<Pedido> pedidosFiltrados2 = this.pedidoService.buscarTodosFiltros("PDD-001", null, null);
        pedidosFiltrados2.forEach(System.out::println);

        List<Pedido> pedidosFiltrados3 = this.pedidoService.buscarTodosFiltros("PDD-001", "Laptop", null);
        pedidosFiltrados3.forEach(System.out::println);
        */

        Optional<Pedido> pedido = this.pedidoService.buscarPorNumeroNative("PDD-001");
        pedido.ifPresent(System.out::println);

        Optional<Pedido> pedido2 = this.pedidoService.buscarPorNumeroNamed("PDD-001");
        pedido2.ifPresent(System.out::println);

        List<Pedido> pedido3 = this.pedidoService.buscarTodos();
        pedido3.forEach(System.out::println);


        return 0;
 
    }
 
 
}
 
