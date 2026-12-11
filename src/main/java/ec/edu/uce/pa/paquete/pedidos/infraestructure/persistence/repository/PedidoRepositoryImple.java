package ec.edu.uce.pa.paquete.pedidos.infraestructure.persistence.repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;



import ec.edu.uce.pa.paquete.pedidos.domain.model.Pedido;
import ec.edu.uce.pa.paquete.pedidos.domain.repository.PedidoRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;

@ApplicationScoped
public class PedidoRepositoryImple implements PedidoRepository {

    @Inject
    private EntityManager entityManager;


    @Override
    public void created(Pedido pedido) {
        this.entityManager.persist(pedido);
    }

    @Override
    public Optional<Pedido> read(Integer id) {
        Pedido pedido = this.entityManager.find(Pedido.class, id);
        return Optional.ofNullable(pedido);
    }

    @Override
    public void update(Pedido pedido) {
        this.entityManager.merge(pedido);
    }

    @Override
    public void delete(Integer id) {
        Optional<Pedido> pedido = this.read(id);
        pedido.ifPresent(this.entityManager::remove);
    }

    @Override
    public Optional<Pedido> readByNumber(String numero) {
        TypedQuery<Pedido> query = this.entityManager.createQuery("SELECT p FROM Pedido p WHERE p.numero = :numero", Pedido.class);
        query.setParameter("numero", numero);
        Pedido pedido = null;
        if (!query.getResultList().isEmpty()) {
            pedido = query.getResultList().get(0);
        }
        return Optional.ofNullable(pedido);
    }

    @Override
    public List<Pedido> readByPrecioMayores(Double precio) {
        TypedQuery<Pedido> query = this.entityManager.createQuery("SELECT p FROM Pedido p WHERE p.precio >= :precio", Pedido.class);
        query.setParameter("precio", precio);
        return query.getResultList();
    }

    @Override
    public Optional<Pedido> readByProductoTexto(String producto) {
        TypedQuery<Pedido> query = this.entityManager.createQuery("SELECT p FROM Pedido p WHERE LOWER(p.producto) LIKE LOWER(:producto)", Pedido.class);
        query.setParameter("producto","%" + producto + "%");
        Pedido pedido = null;
        if (!query.getResultList().isEmpty()) {
            pedido = query.getResultList().get(0);
        }
        return Optional.ofNullable(pedido);
    }

    @Override
    public List<Pedido> readByPrecioRango(Double minimo, Double maximo) {
        TypedQuery<Pedido> query = this.entityManager.createQuery("SELECT p FROM Pedido p WHERE p.precio BETWEEN :minimo AND :maximo", Pedido.class);
        query.setParameter("minimo", minimo);
        query.setParameter("maximo", maximo);
        return query.getResultList();
    }

    @Override
    public Long count() {
        TypedQuery<Long> query = this.entityManager.createQuery("SELECT COUNT(p) FROM Pedido p", Long.class);
        return query.getSingleResult();
    }

    @Override
    public List<Pedido> readByAll() {
        TypedQuery<Pedido> query = this.entityManager.createQuery("SELECT p FROM Pedido p", Pedido.class);
        return query.getResultList();
    }

    @Override
    public List<Pedido> readByProductoTextoNative(String producto) {
        TypedQuery <Pedido> query = this.entityManager.createNativeQuery("SELECT * FROM pedidos p WHERE LOWER(p.pedd_producto) LIKE LOWER(:producto)",Pedido.class );
        query.setParameter("producto", "%" + producto + "%");
        return query.getResultList();
    }

    @Override
    public List<Pedido> readByPrecioMayorNative(Double precio) {
        TypedQuery <Pedido> query = this.entityManager.createNativeQuery("SELECT * FROM pedidos p WHERE p.pedd_precio > :precio", Pedido.class);
        query.setParameter("precio", precio);
        return query.getResultList();
    }

    @Override
    public Optional<Pedido> readByNumeroNamed(String numero) {
        TypedQuery <Pedido> query = this.entityManager.createNamedQuery("Pedido.buscarPorNumero", Pedido.class);
        query.setParameter("numero", numero);
        Pedido pedido = null;
        if (!query.getResultList().isEmpty()) {
            pedido = query.getResultList().get(0);
        }
        return Optional.ofNullable(pedido);
    }

    @Override
    public Optional<Pedido> readByProductoTextoNamed(String producto) {
        TypedQuery<Pedido> query = this.entityManager.createNamedQuery("Pedido.buscarPorProducto", Pedido.class);
        query.setParameter("producto", "%" + producto + "%");
        Pedido pedido = null; 
        if (!query.getResultList().isEmpty()) {
            pedido = query.getResultList().get(0);
        }
        return Optional.ofNullable(pedido);
    }

    @Override
    public List<Pedido> readByProductoTextoNamedNative(String producto) {
        TypedQuery<Pedido> query = this.entityManager.createNamedQuery("Pedido.buscarPorProductoNamedNative", Pedido.class);
        query.setParameter("producto", "%" + producto + "%");
        return query.getResultList();
    }

    @Override
    public Optional<Pedido> readbyNombreProductoCriteria(String producto) {
        CriteriaBuilder myBuilder = this.entityManager.getCriteriaBuilder();
        CriteriaQuery<Pedido> myQuery = myBuilder.createQuery(Pedido.class);
        Root<Pedido> entidad = myQuery.from(Pedido.class);

        Predicate condicion = myBuilder.equal(entidad.get("producto"), producto);
        myQuery.select(entidad).where(condicion);

        TypedQuery<Pedido> query = this.entityManager.createQuery(myQuery);
        Pedido pedido = null;
        if (!query.getResultList().isEmpty()) {
            pedido = query.getResultList().get(0);
        }
        return Optional.ofNullable(pedido);

    }

    @Override
    public List<Pedido> readByProductTextCriteria(String producto) {
    CriteriaBuilder myBuilder = this.entityManager.getCriteriaBuilder();
    CriteriaQuery<Pedido> myQuery = myBuilder.createQuery(Pedido.class);
    Root<Pedido> entidad = myQuery.from(Pedido.class);

    Predicate condicion = myBuilder.like(myBuilder.lower(entidad.get("producto")),
            "%" + producto.toLowerCase() + "%");

    myQuery.select(entidad).where(condicion);

    TypedQuery<Pedido> query = this.entityManager.createQuery(myQuery);

    return query.getResultList();
    }

    @Override
    public List<Pedido> readByPriceBetweenCriteria(Double precioMinimo, Double precioMaximo) {
    CriteriaBuilder myBuilder = this.entityManager.getCriteriaBuilder();
    CriteriaQuery<Pedido> myQuery = myBuilder.createQuery(Pedido.class);
    Root<Pedido> entidad = myQuery.from(Pedido.class);

    Predicate condicion = myBuilder.and(
            myBuilder.greaterThanOrEqualTo(entidad.<Double>get("precio"), precioMinimo),
            myBuilder.lessThanOrEqualTo(entidad.<Double>get("precio"), precioMaximo));

    myQuery.select(entidad).where(condicion);
    TypedQuery<Pedido> query = this.entityManager.createQuery(myQuery);
    return query.getResultList();
}

    @Override
    public List<Pedido> readAllFiltros(String numero, String producto, Double precioMinimo) {
        // 1.Creamos la Clase que va a construir la consulta
        CriteriaBuilder myBuilder = this.entityManager.getCriteriaBuilder();

        // 2. Definir qué me va a responder la consulta
        CriteriaQuery<Pedido> myQuery = myBuilder.createQuery(Pedido.class);

        // 3. Definimos la tabla a la que vamos a consultar
        Root<Pedido> entidad = myQuery.from(Pedido.class);

        List<Predicate> condiciones = new ArrayList<>();

        if(numero != null){

        //numero = numero
        Predicate condicionNumero = myBuilder.equal(entidad.get("numero"), numero);
        condiciones.add(condicionNumero);
        }

        if(producto != null){
        //producto like %producto%
        Predicate condicionProducto = myBuilder.like(entidad.get("producto"), "%" + producto + "%");
        condiciones.add(condicionProducto);
        }

        if(precioMinimo != null){
        //precio >= precioMinimo
        Predicate condicionPrecio = myBuilder.greaterThanOrEqualTo(entidad.get("precio"), precioMinimo);
        condiciones.add(condicionPrecio);
        }
        // 5. Definimos el SELECT de la consulta
        myQuery.select(entidad).where(condiciones);

        TypedQuery<Pedido> query = this.entityManager.createQuery(myQuery);
        
        return query.getResultList() ;
    }

    @Override
    public Double minPrecio() {
        TypedQuery<Double> query = this.entityManager.createQuery("SELECT MIN(p.precio) FROM Pedido p", Double.class);
        return query.getSingleResult();
    }

    

  

}
