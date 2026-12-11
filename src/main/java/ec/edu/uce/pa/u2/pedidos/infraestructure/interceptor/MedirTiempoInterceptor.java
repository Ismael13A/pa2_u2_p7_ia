package ec.edu.uce.pa.u2.pedidos.infraestructure.interceptor;

import ec.edu.uce.pa.u2.pedidos.domain.model.Auditoria;
import ec.edu.uce.pa.u2.pedidos.domain.repository.AuditoriaRepository;
import jakarta.inject.Inject;
import jakarta.interceptor.AroundInvoke;
import jakarta.interceptor.Interceptor;
import jakarta.interceptor.InvocationContext;

@MedirTiempo
@Interceptor
public class MedirTiempoInterceptor {

    @Inject
    private AuditoriaRepository auditoriaRepository;

    @AroundInvoke
    public Object medirTiempo(InvocationContext context)throws Exception{
        long inicio = System.currentTimeMillis();
        Object resultado = context.proceed();
        long fin = System.currentTimeMillis();
        System.out.println("Timepo de ejecucion= "+ context.getMethod().getName() + " "+ (fin-inicio)+" ms");

        Auditoria auditoria =  new Auditoria();
        auditoria.setNombreMetodo(context.getMethod().getName());
        auditoria.setTiempodeEjecucion(fin-inicio);
        this.auditoriaRepository.create(auditoria);

        return resultado;
    }

}
