package com.uns.controller;

import com.uns.dao.GrupoDao;
import com.uns.entities.Grupo;
import jakarta.annotation.PostConstruct;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Named;
import java.io.Serializable;
import java.util.List;

@Named
@ViewScoped
public class GrupoBean implements Serializable {

    private Grupo grupo;
    private List<Grupo> listaGrupos;
    private GrupoDao grupoDao;

    @PostConstruct
    public void init() {
        grupoDao = new GrupoDao();
        this.grupo = new Grupo();
        listar();
    }

    public void listar() {
        listaGrupos = grupoDao.findAll();
    }

    public void guardar() {
        try {
            if (grupo.getId() != null) {
                grupoDao.update(grupo);
                msg("Grupo Actualizado");
            } else {
                grupoDao.create(grupo);
                msg("Grupo Creado");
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
            grupoDao.delete(grupo.getId());
            msg("Grupo Eliminado");
            limpiar();
            listar();
        } catch (Exception e) {
            msgError("Error al eliminar");
        }
    }

    public void limpiar() {
        this.grupo = new Grupo();
    }

    public void seleccionar(Grupo g) {
        this.grupo = g;
    }

    private void msg(String texto) {
        FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(FacesMessage.SEVERITY_INFO, "Info", texto));
    }
    private void msgError(String texto) {
        FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(FacesMessage.SEVERITY_ERROR, "Error", texto));
    }

    // Getters y Setters
    public Grupo getGrupo() { return grupo; }
    public void setGrupo(Grupo grupo) { this.grupo = grupo; }
    public List<Grupo> getListaGrupos() { return listaGrupos; }
}