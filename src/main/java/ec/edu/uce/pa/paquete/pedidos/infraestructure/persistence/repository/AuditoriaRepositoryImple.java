package ec.edu.uce.pa.paquete.pedidos.infraestructure.persistence.repository;

import ec.edu.uce.pa.paquete.pedidos.domain.model.Auditoria;
import ec.edu.uce.pa.paquete.pedidos.domain.repository.AuditoriaRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;

@ApplicationScoped
public class AuditoriaRepositoryImple implements AuditoriaRepository {

    @Inject
    private EntityManager entityManager;

    @Override
    public void created(Auditoria auditoria) {
        this.entityManager.persist(auditoria);
    }

}
