package com.uce.ec.prueba2.progra2;

import java.sql.Date;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import com.uce.ec.prueba2.progra2.model.Auto;
import com.uce.ec.prueba2.progra2.service.AutoService;

import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;

@QuarkusMain
public class Main implements QuarkusApplication {

    @Inject
    private AutoService autoService;

    public static void main(String[] args) {
        Quarkus.run(Main.class, args);
    }

    @Override
    public int run(String... args) throws Exception {

        System.out.println("Hello Quarkus!");

       
        Auto a1 = new Auto();
        a1.setPlaca("PPA-684");
        a1.setMarca("hyundai");
        a1.setModelo("excell");
        a1.setPrecio(12000.0);
        a1.setAnio_fabricacion(Date.valueOf(LocalDate.of(2000, 29, 1)));
        a1.setFecha_registro(Date.valueOf(LocalDate.now()));
        this.autoService.guardar(a1);

        
        Optional<Auto> encontradoId = this.autoService.buscarPorId(a1.getId());
        if (encontradoId.isPresent()) {
            System.out.println("auto encontrado por id: " + encontradoId.get());
        } else {
            System.out.println("auto no encontrado por id");
        }

       
        a1.setPrecio(13000.0);
        this.autoService.actualizar(a1);

        
        Optional<Auto> porPlacaOk = this.autoService.buscarPorPlaca("PPA-684");
        if (porPlacaOk.isPresent()) {
            System.out.println("placa encontrada: " + porPlacaOk.get());
        } else {
            System.out.println("placa no encontrada");
        }

        Optional<Auto> porPlacaNoExiste = this.autoService.buscarPorPlaca("no existe");
        if (porPlacaNoExiste.isPresent()) {
            System.out.println("placa encontrada: " + porPlacaNoExiste.get());
        } else {
            System.out.println("placa no encontrada");
        }

        
        List<Auto> mayoresPrecio = this.autoService.buscarPorPrecioMayorNative(15000.0);
        mayoresPrecio.forEach(System.out::println);

        
        List<Auto> filtroUno = this.autoService.buscarTodoFiltros("Hyundai", null, null, null);
        filtroUno.forEach(System.out::println);

        
        List<Auto> filtroVarios = this.autoService.buscarTodoFiltros(
                "Hyundai", "%Excell%", Date.valueOf(LocalDate.of(2020, 1, 1)), 25000.0);
        filtroVarios.forEach(System.out::println);

        
        List<Auto> sinFiltros = this.autoService.buscarTodoFiltros(null, null, null, null);
        sinFiltros.forEach(System.out::println);

        
        this.autoService.eliminar(a1.getId());

        return 0;
    }
}