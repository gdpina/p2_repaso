package ec.edu.uce.pa.paquete.pedidos.domain.model;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.NamedNativeQueries;
import jakarta.persistence.NamedNativeQuery;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

@NamedQueries({
    @NamedQuery(name = "Pedido.buscarPorNumero", query = "SELECT p FROM Pedido p WHERE p.numero = :numero", resultClass = Pedido.class),
    @NamedQuery(name = "Pedido.buscarPorProducto", query = "SELECT p FROM Pedido p WHERE LOWER(p.producto) LIKE LOWER(:producto)", resultClass = Pedido.class)
})

@NamedNativeQueries({
    @NamedNativeQuery(name = "Pedido.buscarPorProductoNamedNative", query = "SELECT * FROM pedidos p WHERE LOWER(p.pedd_producto) LIKE LOWER(:producto)", resultClass = Pedido.class)
})

@Entity
@Table(name = "pedidos")
public class Pedido {

    @Id
    @Column(name = "pedd_id")
    @SequenceGenerator(name = "pedd_seq", sequenceName = "pedd_seq_db",allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "pedd_seq")
    private Integer id;
    
    @Column(name = "pedd_numero")
    private String numero;

    @Column(name = "pedd_producto")
    private String producto;

    @Column(name = "pedd_precio")
    private Double precio; 

    @Column(name = "pedd_fecha")
    private LocalDateTime fecha;

    @Override
    public String toString() {
        return "Pedido [id=" + id + ", numero=" + numero + ", producto=" + producto + ", precio=" + precio + ", fecha="
                + fecha + "]";
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    public String getProducto() {
        return producto;
    }

    public void setProducto(String producto) {
        this.producto = producto;
    }

    public Double getPrecio() {
        return precio;
    }

    public void setPrecio(Double precio) {
        this.precio = precio;
    }

    public LocalDateTime getFecha() {
        return fecha;
    }

    public void setFecha(LocalDateTime fecha) {
        this.fecha = fecha;
    }

    
    

}
