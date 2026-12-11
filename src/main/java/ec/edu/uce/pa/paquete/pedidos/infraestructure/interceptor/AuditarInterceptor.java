package ec.edu.uce.pa.paquete.pedidos.infraestructure.interceptor;

import java.time.LocalDateTime;
import java.util.Arrays;

import ec.edu.uce.pa.paquete.pedidos.domain.model.Auditoria;
import ec.edu.uce.pa.paquete.pedidos.domain.repository.AuditoriaRepository;
import jakarta.annotation.Priority;
import jakarta.inject.Inject;
import jakarta.interceptor.AroundInvoke;
import jakarta.interceptor.Interceptor;
import jakarta.interceptor.InvocationContext;

@Interceptor
@Auditar
@Priority(Interceptor.Priority.APPLICATION)
public class AuditarInterceptor {

    @Inject 
    private AuditoriaRepository auditoriaRepository;

    @AroundInvoke
    public Object invocar(InvocationContext context) throws Exception{
        String nombreMetodo = context.getMethod().getName();
        Long inicio = System.currentTimeMillis();
        Object resultado = context.proceed();
        Long fin = System.currentTimeMillis();
        Long tiempoEjecucion = fin - inicio;
        System.out.println("Tiempo de ejecucion: " + tiempoEjecucion + " ms " + " Nombre del Metodoo: " + nombreMetodo);

        Auditoria auditoria = new Auditoria();
        auditoria.setNombreMetodo(nombreMetodo);
        auditoria.setArgumentos(Arrays.toString(context.getParameters()));
        auditoria.setFechaEjecucion(LocalDateTime.now());
        auditoria.setTiempoEjecucion(tiempoEjecucion);
        this.auditoriaRepository.created(auditoria);
        
        return resultado;
    }

}
