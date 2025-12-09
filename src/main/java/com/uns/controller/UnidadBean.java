package com.uns.controller;

import com.uns.dao.UnidadDao;
import com.uns.entities.Unidad;
import jakarta.annotation.PostConstruct;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Named;
import java.io.Serializable;
import java.util.List;

@Named
@ViewScoped
public class UnidadBean implements Serializable {

    private Unidad unidad;
    private List<Unidad> listaUnidades;
    private UnidadDao unidadDao;

    @PostConstruct
    public void init() {
        unidadDao = new UnidadDao();
        this.unidad = new Unidad();
        listar(); // Carga la tabla al entrar a la página
    }

    public void listar() {
        listaUnidades = unidadDao.findAll();
    }

    public void guardar() {
        try {
            if (unidad.getId() != null) {
                unidadDao.update(unidad);
                msg("Unidad Actualizada");
            } else {
                unidadDao.create(unidad);
                msg("Unidad Creada");
            }
            limpiar();
            listar();
        } catch (Exception e) {
            msgError("Error al guardar");
            e.printStackTrace();
        }
    }

    public void eliminar() {
        try {
            unidadDao.delete(unidad.getId());
            msg("Unidad Eliminada");
            limpiar();
            listar();
        } catch (Exception e) {
            msgError("Error al eliminar");
        }
    }

    public void limpiar() {
        this.unidad = new Unidad();
    }
    
    public void seleccionar(Unidad u) {
        this.unidad = u;
    }

    // Métodos auxiliares para mensajes
    private void msg(String texto) {
        FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(FacesMessage.SEVERITY_INFO, "Éxito", texto));
    }
    private void msgError(String texto) {
        FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(FacesMessage.SEVERITY_ERROR, "Error", texto));
    }

    // Getters y Setters
    public Unidad getUnidad() { return unidad; }
    public void setUnidad(Unidad unidad) { this.unidad = unidad; }
    public List<Unidad> getListaUnidades() { return listaUnidades; }
}