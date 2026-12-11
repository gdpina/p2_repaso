package ec.edu.uce.pa.paquete.pedidos.domain.repository;

import ec.edu.uce.pa.paquete.pedidos.domain.model.Auditoria;

public interface AuditoriaRepository {

    public void created(Auditoria auditoria);
}
