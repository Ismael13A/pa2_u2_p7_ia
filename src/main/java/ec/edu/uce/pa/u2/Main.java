package ec.edu.uce.pa.u2;
 
import java.util.Optional;

import ec.edu.uce.pa.u2.pedidos.application.PedidoService;
import ec.edu.uce.pa.u2.pedidos.domain.model.Pedido;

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
 
    
   //CREATE (insert)
        //READ (find)
        Optional<Pedido> pedido2 = this.pedidoService.buscarPorId(2);
        if(pedido2.isPresent()) {
            System.out.println("Pedido encontrado: " + pedido2.get());
        } else {
            System.out.println("Pedido no encontrado");
        }
 
        Pedido pedido = new Pedido();
        pedido.setProducto("Laptop");
        pedido.setPrecio(888.8);
        pedido.setFecha(java.time.LocalDateTime.now());
        pedido.setNumero("PDD-001");
        this.pedidoService.guardar(pedido);
 
        Pedido pedido3 = new Pedido();
        pedido3.setProducto("Laptop");
        pedido3.setPrecio(888.8);
        pedido3.setFecha(java.time.LocalDateTime.now());
        pedido3.setNumero("PDD-002");
        this.pedidoService.guardar(pedido3);
 
        //READ By Number
        Optional<Pedido> pedidoByNumero = this.pedidoService.buscarPorNumero("PDD-001");
        if(pedidoByNumero.isPresent()) {
            System.out.println("Pedido encontrado: " + pedidoByNumero.get());
        } else {
            System.out.println("Pedido no encontrado");
        }
 
 
 
        Optional<Pedido> pedidoByNymeroNativo = this.pedidoService.buscarPorNumeroNative("PDD-002");
        if(pedidoByNymeroNativo.isPresent()) {
            System.out.println("NATIVE Pedido encontrado: " + pedidoByNymeroNativo.get());
        } else {
            System.out.println("No se encontró pedido");
        }
 
        List<Pedido> pedidos = pedidoService.buscarTodos();
        for(Pedido p: pedidos) {
            System.out.println(p);
        }
 
        List<Pedido> pedido4 = pedidoService.buscarTodosNative();
        for (Pedido p: pedido4 ) {
            System.out.println(p);
        }
 
        return 0;
 
    }
 
 
}
 
