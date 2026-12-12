package com.uce.ec.prueba2.progra2.model;

import java.sql.Date;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

@Entity
@Table(name = "autos")
public class Auto {

    @Id
    @SequenceGenerator(name = "auto_seq", sequenceName = "auto_seq_db", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "auto_seq")
    @Column(name = "id")
    private Integer id;

    @Column(name = "placa")
    private String placa;

    @Column(name = "marca")
    private String marca;

    @Column(name = "modelo")
    private String modelo;

    @Column(name = "precio")
    private Double precio;

    @Column(name = "anio_fabricacion")
    private Date anio_fabricacion;

    @Column(name = "fecha_registro")
    private Date fecha_registro;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getPlaca() {
        return placa;
    }

    public void setPlaca(String placa) {
        this.placa = placa;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public Double getPrecio() {
        return precio;
    }

    public void setPrecio(Double precio) {
        this.precio = precio;
    }

    public Date getAnio_fabricacion() {
        return anio_fabricacion;
    }

    public void setAnio_fabricacion(Date anio_fabricacion) {
        this.anio_fabricacion = anio_fabricacion;
    }

    public Date getFecha_registro() {
        return fecha_registro;
    }

    public void setFecha_registro(Date fecha_registro) {
        this.fecha_registro = fecha_registro;
    }

    @Override
    public String toString() {
        return "Auto [id=" + id + ", placa=" + placa + ", marca=" + marca + ", modelo=" + modelo + ", precio=" + precio
                + ", anio_fabricacion=" + anio_fabricacion + ", fecha_registro=" + fecha_registro + "]";
    }
}