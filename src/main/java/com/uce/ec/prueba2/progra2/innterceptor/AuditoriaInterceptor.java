package com.uce.ec.prueba2.progra2.innterceptor;
import java.time.LocalDateTime;

import com.uce.ec.prueba2.progra2.model.Auditoria;
import com.uce.ec.prueba2.progra2.repository.AuditoriaRepository;

import jakarta.inject.Inject;
import jakarta.interceptor.AroundInvoke;
import jakarta.interceptor.Interceptor;
import jakarta.interceptor.InvocationContext;

@Interceptor
@Auditar
public class AuditoriaInterceptor {

    @Inject
    private AuditoriaRepository auditoriaRepository;

    @AroundInvoke
    public Object auditarMetodo(InvocationContext context) throws Exception {
        long inicio = System.currentTimeMillis();
        Object resultado = context.proceed();
        long fin = System.currentTimeMillis();

        long tiempoMs = fin - inicio;
        System.out.println("tiempo de ejecucion: " + context.getMethod().getName() + ": " + tiempoMs + " ms");

        Auditoria auditoria = new Auditoria();
        auditoria.setNombreMetodo(context.getMethod().getName());
        auditoria.setFechaHoraEjecucion(LocalDateTime.now());
        auditoria.setTiempoEjecucionMs(tiempoMs);
        this.auditoriaRepository.create(auditoria);

        return resultado;
    }
}