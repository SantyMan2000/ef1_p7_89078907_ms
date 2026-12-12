package com.uce.ec.prueba2.progra2.repository;

import java.sql.Date;
import java.util.List;
import java.util.Optional;

import com.uce.ec.prueba2.progra2.model.Auto;

public interface AutoRepository {

    public void crear(Auto auto);

    public Optional<Auto> read(Integer id);

    public void update(Auto auto);

    public void delete(Integer id);

    
    public Optional<Auto> readByPlaca(String placa);
  
    public List<Auto> readByPrecioMayorNative(Double precio);
 
    public List<Auto> readAllFiltros(String marca, String modelo, Date anio_fabricacion, Double precio);
}