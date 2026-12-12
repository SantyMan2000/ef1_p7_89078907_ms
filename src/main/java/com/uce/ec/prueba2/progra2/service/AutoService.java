package com.uce.ec.prueba2.progra2.service;

import java.sql.Date;
import java.util.List;
import java.util.Optional;

import com.uce.ec.prueba2.progra2.innterceptor.Auditar;
import com.uce.ec.prueba2.progra2.model.Auto;
import com.uce.ec.prueba2.progra2.repository.AutoRepository;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class AutoService {

    @Inject
    private AutoRepository ar;

    @Auditar
    public void guardar(Auto auto) {
        this.ar.crear(auto);
    }

    @Auditar
    public Optional<Auto> buscarPorId(Integer id) {
        return this.ar.read(id);
    }

    @Auditar
    public void actualizar(Auto auto) {
        this.ar.update(auto);
    }

    @Auditar
    public void eliminar(Integer id) {
        this.ar.delete(id);
    }
    
    public Optional<Auto> buscarPorPlaca(String placa) {
        return this.ar.readByPlaca(placa);
    }

    public List<Auto> buscarPorPrecioMayorNative(Double precio) {
        return this.ar.readByPrecioMayorNative(precio);
    }
   
    public List<Auto> buscarTodoFiltros(String marca, String modelo, Date anio_fabricacion, Double precio) {
        return this.ar.readAllFiltros(marca, modelo, anio_fabricacion, precio);
    }
}