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
        
        Pedido pedido = new Pedido();
        pedido.setNumero("PDD-001");
        pedido.setPrecio(800.0);
        pedido.setFecha(LocalDateTime.now());
        pedido.setProducto("Laptop");

        Optional<Pedido> pedidoByNumberNamed = this.pedidoService.buscarPorNumeroNamed("PDD-001");
        if(pedidoByNumberNamed.isPresent()){
            System.out.println("Pedido encotnrado");

        }else{
            System.out.println("Pedido no encotnrado");
        }

         Optional<Pedido> pedidoByProductoNamed = this.pedidoService.buscarPorProductoNamed("Laptop");
        if(pedidoByProductoNamed.isPresent()){
            System.out.println("Pedido encotnrado");

        }else{
            System.out.println("Pedido no encotnrado");
        }
    
        return 0;
 
    }
 
 
}
 
