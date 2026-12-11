package ec.edu.uce.pa.paquete.pedidos.application;

import java.util.List;
import java.util.Optional;

import ec.edu.uce.pa.paquete.pedidos.domain.model.Pedido;
import ec.edu.uce.pa.paquete.pedidos.domain.repository.PedidoRepository;
import ec.edu.uce.pa.paquete.pedidos.infraestructure.interceptor.Auditar;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.TypedQuery;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class PedidoService {

    @Inject
    private PedidoRepository pedidoRepository;

    @Auditar
    public void guardar(Pedido pedido){
        this.pedidoRepository.created(pedido);
    }

    public Optional<Pedido> buscarPorId(Integer id){
        return this.pedidoRepository.read(id);
    }

    @Auditar
    public void actualizar(Pedido pedido){
        this.pedidoRepository.update(pedido);
    }

    @Auditar
    public void eliminar(Integer id){
        this.pedidoRepository.delete(id);
    }

    public Optional<Pedido> buscarPorNumero(String numero){
        return this.pedidoRepository.readByNumber(numero);
    }

    public List<Pedido> buscarPrecioMayores(Double precio) {
        return this.pedidoRepository.readByPrecioMayores(precio);
    }

  
    public Optional<Pedido> buscarProductoTexto(String producto) {
       return this.pedidoRepository.readByProductoTexto(producto);
    }

 
    public List<Pedido> buscarPrecioRango(Double minimo, Double maximo) {
        return this.pedidoRepository.readByPrecioRango(minimo, maximo);
    }

    
    public Long count() {
        return this.pedidoRepository.count();
    }

  
    public List<Pedido> readByAll() {
        return this.pedidoRepository.readByAll();
    }

    public List<Pedido> buscarProductoTextoNative(String producto) {
        return this.pedidoRepository.readByProductoTextoNative(producto);
    }
    
    public List<Pedido> buscarPrecioMayorNative(Double precio) {
     return this.pedidoRepository.readByPrecioMayorNative(precio);   
    }

    public Optional<Pedido> buscarPorNumeroNamed(String numero){
        return this.pedidoRepository.readByNumeroNamed(numero);
    }

    public Optional<Pedido> buscarProductoTextoNamed(String producto) {
        return this.pedidoRepository.readByProductoTextoNamed(producto);  
    }

    public List<Pedido> buscarPorNombreNamedNative(String producto){
        return this.pedidoRepository.readByProductoTextoNamedNative(producto);
    }

    public Optional<Pedido> buscarNombreProductoCriteria(String producto) {
        return this.pedidoRepository.readbyNombreProductoCriteria(producto);
    }

    public List<Pedido> buscarProductTextCriteria(String producto) {
        return this.pedidoRepository.readByProductTextCriteria(producto);
    }

    public List<Pedido> buscarPorPrecioEntreCriteria(Double precioMinimo, Double precioMaximo) {
        return this.pedidoRepository.readByPriceBetweenCriteria(precioMinimo, precioMaximo);
    }

    public  List<Pedido> buscarTodoCriteria(String numero, String producto, double precioMinimo){
        return this.pedidoRepository.readAllFiltros(numero, producto, precioMinimo);
    }

     public Double minPrecio() {
        return this.pedidoRepository.minPrecio();
    }
}
