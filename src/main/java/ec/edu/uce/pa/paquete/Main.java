package ec.edu.uce.pa.paquete;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import ec.edu.uce.pa.paquete.pedidos.application.PedidoService;
import ec.edu.uce.pa.paquete.pedidos.domain.model.Pedido;
import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;

@QuarkusMain
public class Main implements QuarkusApplication {

    @Inject
    private PedidoService pedidoService;

    public static void main(String[] args) {
        Quarkus.run(Main.class,args);
    }

    @Override
    public int run(String... args) throws Exception {

        /* 
        Pedido pedido = new Pedido();
        pedido.setNumero("PD-001");
        pedido.setProducto("Agua");
        pedido.setPrecio(1.00);
        pedido.setFecha(LocalDateTime.now());
        this.pedidoService.guardar(pedido);

        Pedido pedido1 = new Pedido();
        pedido1.setNumero("PD-002");
        pedido1.setProducto("Pan");
        pedido1.setPrecio(5.00);
        pedido1.setFecha(LocalDateTime.now());
        this.pedidoService.guardar(pedido1);

        Pedido pedido2 = new Pedido();
        pedido2.setNumero("PD-003");
        pedido2.setProducto("Jamon");
        pedido2.setPrecio(10.00);
        pedido2.setFecha(LocalDateTime.now());
        this.pedidoService.guardar(pedido2);

        Pedido pedido4 = new Pedido();
        pedido4.setNumero("PD-004");
        pedido4.setProducto("Harina Pan");
        pedido4.setPrecio(6.00);
        pedido4.setFecha(LocalDateTime.now());
        this.pedidoService.guardar(pedido4);

        Optional<Pedido> pdd1 = this.pedidoService.buscarPorId(1);
        if (pdd1.isPresent()) {
            System.out.println("Pedido encontrado: " + pdd1.get());
        }else {
            System.out.println("Pedido no encontrado...");
        }

        pedido.setPrecio(2.00);
        this.pedidoService.actualizar(pedido);
        System.out.println("Pedido actualizado: " + pedido.getPrecio());

        this.pedidoService.eliminar(4);
        System.out.println("Pedido eliminado...");
        
        Optional<Pedido> pedd2 = this.pedidoService.buscarPorNumero("PD-002");
        if (pedd2.isPresent()) {
            System.out.println("Pedido encontrado: " + pedd2.get());
        } else{
            System.out.println("Pedido no encontrado...");
        }

        List<Pedido> pdd3 = this.pedidoService.buscarPrecioMayores(2.00);
        pdd3.forEach(System.out::println);

        Optional<Pedido> pdd4 = this.pedidoService.buscarProductoTexto("a");
        if (pdd4.isPresent()) {
            System.out.println("Pedido Encontrado: " + pdd4.get());
        }else {
            System.out.println("Pedido no encontrado...");
        }

        List<Pedido> pdd5 = this.pedidoService.buscarPrecioRango(5.00, 15.00);
        pdd5.forEach(System.out::println);
        
        Long count = this.pedidoService.count();
        System.out.println("Total de pedido: " + count);

        List<Pedido> pdd6 = this.pedidoService.readByAll();
        pdd6.forEach(System.out::println);

        List<Pedido> pedd7 = this.pedidoService.buscarProductoTextoNative("Am");
        pedd7.forEach(System.out::println);

        List<Pedido> pedd8 = this.pedidoService.buscarPrecioMayorNative(5.00);
        pedd8.forEach(System.out::println);

        Optional<Pedido> pedd9 = this.pedidoService.buscarPorNumeroNamed("PD-001");
        if (pedd9.isPresent()) {
            System.out.println("Pedido encontrado: " + pedd9.get());
        } else { 
            System.out.println("Pedido no encontrado...");
        }

        Optional<Pedido> pedd10 = this.pedidoService.buscarProductoTextoNamed("Gu");
        if (pedd10.isPresent()) {
            System.out.println("Pedido encontrado: " + pedd10.get());
        } else { 
            System.out.println("Pedido no encontrado...");
        }

        List<Pedido> pedd11 = this.pedidoService.buscarPorNombreNamedNative("a");
        pedd11.forEach(System.out::println);

        Optional<Pedido> pedd12 = this.pedidoService.buscarNombreProductoCriteria("Agua");
        if (pedd12.isPresent()) {
            System.out.println("Pedido encontrado: " + pedd12.get());
        }else { 
            System.out.println("Pedido no encontrado...");
        }

        List<Pedido> pedd12 = this.pedidoService.buscarProductTextCriteria("a");
        pedd12.forEach(System.out::println);

        List<Pedido> pedd13 = this.pedidoService.buscarPorPrecioEntreCriteria(4.00, 6.00);
        pedd13.forEach(System.out::println);
        
        List<Pedido> pedidosCriteria = this.pedidoService.buscarTodoCriteria("PD-001", "Agua", 2.00);
        if (!pedidosCriteria.isEmpty()) {
        System.out.println("Pedidos encontrados:");
        pedidosCriteria.forEach(System.out::println);
        } else {
        System.out.println("No se encontraron pedidos");
        }

        Double min = this.pedidoService.minPrecio();
        System.out.println("Precio minimo: " + min);

        */
       
        Pedido pedido = new Pedido();
        pedido.setNumero("PD-005");
        pedido.setProducto("Samsung");
        pedido.setPrecio(130.00);
        this.pedidoService.guardar(pedido);

        pedido.setPrecio(150.00);
        this.pedidoService.actualizar(pedido);
        System.out.println("Pedido actualizado: " + pedido.getPrecio());

        this.pedidoService.eliminar(2);
        System.out.println("Pedido eliminado...");
            
        
       

        
        return 0;
    }
    
}
