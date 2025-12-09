package com.uns.controller;

import com.uns.dao.GrupoDao;
import com.uns.dao.MaterialDao;
import com.uns.dao.UnidadDao;
import com.uns.entities.Grupo;
import com.uns.entities.Material;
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
public class MaterialBean implements Serializable {

    private Material material;
    private List<Material> listaMateriales;
    
    // Variables temporales para capturar la selección del combo
    private Long idGrupoSeleccionado;
    private Long idUnidadSeleccionada;

    private List<Grupo> listaGrupos;
    private List<Unidad> listaUnidades;
    
    private MaterialDao materialDao;
    private GrupoDao grupoDao;
    private UnidadDao unidadDao;

    @PostConstruct
    public void init() {
        materialDao = new MaterialDao();
        grupoDao = new GrupoDao();
        unidadDao = new UnidadDao();
        this.material = new Material();
        listar();
        cargarCombos();
    }

    public void listar() {
        listaMateriales = materialDao.findAll();
    }
    
    public void cargarCombos() {
        listaGrupos = grupoDao.findAll();
        listaUnidades = unidadDao.findAll();
    }

    public void guardar() {
        try {
            // Buscamos los objetos completos usando los IDs seleccionados
            if (idGrupoSeleccionado != null) {
                Grupo g = grupoDao.findById(idGrupoSeleccionado);
                material.setGrupo(g);
            }
            if (idUnidadSeleccionada != null) {
                Unidad u = unidadDao.findById(idUnidadSeleccionada);
                material.setUnidad(u);
            }

            if (material.getId() != null) {
                materialDao.update(material);
                msg("Material Actualizado");
            } else {
                if(material.getEstado() == null) material.setEstado("Activo");
                material.setFechaCreacion(new java.util.Date());
                materialDao.create(material);
                msg("Material Creado");
            }
            limpiar();
            listar();
        } catch (Exception e) {
            e.printStackTrace();
            msgError("Error al guardar");
        }
    }

    public void eliminar() {
        try {
            materialDao.delete(material.getId());
            msg("Material Eliminado");
            limpiar();
            listar();
        } catch (Exception e) {
            msgError("Error");
        }
    }

    public void limpiar() {
        this.material = new Material();
        this.idGrupoSeleccionado = null;
        this.idUnidadSeleccionada = null;
    }
    
    public void seleccionar(Material m) {
        this.material = m;
        // Al editar, pre-cargamos los combos con lo que tiene el material
        if (m.getGrupo() != null) this.idGrupoSeleccionado = m.getGrupo().getId();
        if (m.getUnidad() != null) this.idUnidadSeleccionada = m.getUnidad().getId();
    }
    
    private void msg(String texto) {
        FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(FacesMessage.SEVERITY_INFO, "Info", texto));
    }
    private void msgError(String texto) {
        FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(FacesMessage.SEVERITY_ERROR, "Error", texto));
    }

    // Getters y Setters
    public Material getMaterial() { return material; }
    public void setMaterial(Material material) { this.material = material; }
    public List<Material> getListaMateriales() { return listaMateriales; }
    public List<Grupo> getListaGrupos() { return listaGrupos; }
    public List<Unidad> getListaUnidades() { return listaUnidades; }
    public Long getIdGrupoSeleccionado() { return idGrupoSeleccionado; }
    public void setIdGrupoSeleccionado(Long idGrupoSeleccionado) { this.idGrupoSeleccionado = idGrupoSeleccionado; }
    public Long getIdUnidadSeleccionada() { return idUnidadSeleccionada; }
    public void setIdUnidadSeleccionada(Long idUnidadSeleccionada) { this.idUnidadSeleccionada = idUnidadSeleccionada; }
}