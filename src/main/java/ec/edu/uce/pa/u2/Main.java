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

        this.pedidoService.guardar(pedido);

        Optional<Pedido> pedidoByNumberNamed = this.pedidoService.buscarPorNumeroNamed("PDD-001");
        if(pedidoByNumberNamed.isPresent()){
            System.out.println("Pedido encontrado (Named)");

        }else{
            System.out.println("Pedido no encontrado");
        }

         Optional<Pedido> pedidoByProductoNamed = this.pedidoService.buscarPorProductoNamed("Laptop");
        if(pedidoByProductoNamed.isPresent()){
            System.out.println("Pedido encontrado (Named)");

        }else{
            System.out.println("Pedido no encontrado");
        }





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

        
         Optional<Pedido> pedidoByNumberCriteria = this.pedidoService.buscarPorNumeroCriteria("PDD-001");
        if(pedidoByNumberCriteria.isPresent()){
            System.out.println("Pedido encontrado numero (Criteria): " + pedidoByNumberCriteria.get());

        }else{
            System.out.println("Pedido no encontrado");
        }
        
        List<Pedido> pedidosFiltrados = this.pedidoService.buscarTodosFiltros("PDD-001", "Laptop", 500.0);
        if(!pedidosFiltrados.isEmpty()){
            System.out.println("Pedidos encontrados con filtros: " + pedidosFiltrados);     
        }else {
            System.out.println("No se encontraron pedidos con los filtros especificados");
        }  

         List<Pedido> pedidosFiltrados1 = this.pedidoService.buscarTodosFiltros(null, null, null);
        if(!pedidosFiltrados1.isEmpty()){
            System.out.println("Pedidos encontrados con filtros: " + pedidosFiltrados);     
        }else {
            System.out.println("No se encontraron pedidos con los filtros especificados");
        } 

         List<Pedido> pedidosFiltrados2 = this.pedidoService.buscarTodosFiltros("PDD-001", null, null);
        if(!pedidosFiltrados2.isEmpty()){
            System.out.println("Pedidos encontrados con filtros: " + pedidosFiltrados);     
        }else {
            System.out.println("No se encontraron pedidos con los filtros especificados");
        }

          List<Pedido> pedidosFiltrados3 = this.pedidoService.buscarTodosFiltros("PDD-001", "Laptop", null);
        if(!pedidosFiltrados3.isEmpty()){
            System.out.println("Pedidos encontrados con filtros: " + pedidosFiltrados);     
        }else {
            System.out.println("No se encontraron pedidos con los filtros especificados");
        }





        return 0;
 
    }
 
 
}
 
