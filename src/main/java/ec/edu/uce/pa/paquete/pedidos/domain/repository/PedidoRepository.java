package ec.edu.uce.pa.paquete.pedidos.domain.repository;

import java.util.List;
import java.util.Optional;

import ec.edu.uce.pa.paquete.pedidos.domain.model.Pedido;

public interface PedidoRepository {

    public void created(Pedido pedido);

    public Optional<Pedido> read(Integer id);

    public void update(Pedido pedido);

    public void delete(Integer id);

    public Optional<Pedido> readByNumber(String numero);

    public List<Pedido> readByPrecioMayores(Double precio);

    public Optional<Pedido> readByProductoTexto(String producto);

    public List<Pedido> readByPrecioRango(Double minimo, Double maximo);

    public Long count();

    public List<Pedido> readByAll();

    public List<Pedido> readByProductoTextoNative(String producto);

    public List<Pedido> readByPrecioMayorNative(Double precio);

    public Optional<Pedido> readByNumeroNamed(String numero);

    public Optional<Pedido> readByProductoTextoNamed(String producto);

    public List<Pedido> readByProductoTextoNamedNative(String producto);

    public Optional<Pedido> readbyNombreProductoCriteria(String producto);

    public List<Pedido> readByProductTextCriteria(String producto);

    public List<Pedido> readByPriceBetweenCriteria(Double precioMinimo, Double precioMaximo);

    public List<Pedido> readAllFiltros(String numero, String producto, Double precioMinimo);

    public Double minPrecio();
    
    
}
