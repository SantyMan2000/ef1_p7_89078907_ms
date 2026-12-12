package com.uce.ec.prueba2.progra2.repository;
import java.sql.Date;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import com.uce.ec.prueba2.progra2.model.Auto;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;

@ApplicationScoped
public class AutoRepositoryImpl implements AutoRepository {

    @Inject
    private EntityManager entityManager;

    @Override
    public void crear(Auto auto) {
        this.entityManager.persist(auto);
    }

    @Override
    public Optional<Auto> read(Integer id) {
        Auto auto = this.entityManager.find(Auto.class, id);
        return Optional.ofNullable(auto);
    }

    @Override
    public void update(Auto auto) {
        this.entityManager.merge(auto);
    }

    @Override
    public void delete(Integer id) {
        Optional<Auto> auto = this.read(id);
        auto.ifPresent(this.entityManager::remove);
    }

    @Override
    public Optional<Auto> readByPlaca(String placa) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'readByPlaca'");
    }

    @Override
    public List<Auto> readByPrecioMayorNative(Double precio) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'readByPrecioMayorNative'");
    }

    @Override
    public List<Auto> readAllFiltros(String marca, String modelo, Date anio_fabricacion, Double precio) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'readAllFiltros'");
    }