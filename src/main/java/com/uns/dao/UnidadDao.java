package com.uns.dao;

import com.uns.entities.Unidad;
import com.uns.util.JPAFactory;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
import java.util.List;

public class UnidadDao implements DAO<Unidad> {

    @Override
    public void create(Unidad unidad) {
        EntityManager em = JPAFactory.getFactory().createEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(unidad);
            em.getTransaction().commit();
        } catch (Exception e) {
            if(em.getTransaction().isActive()) em.getTransaction().rollback();
            e.printStackTrace();
        } finally {
            em.close();
        }
    }

    @Override
    public void update(Unidad unidad) {
        EntityManager em = JPAFactory.getFactory().createEntityManager();
        try {
            em.getTransaction().begin();
            em.merge(unidad);
            em.getTransaction().commit();
        } catch (Exception e) {
            if(em.getTransaction().isActive()) em.getTransaction().rollback();
            e.printStackTrace();
        } finally {
            em.close();
        }
    }

    @Override
    public void delete(Object id) {
        EntityManager em = JPAFactory.getFactory().createEntityManager();
        try {
            em.getTransaction().begin();
            Unidad u = em.find(Unidad.class, id);
            if (u != null) {
                em.remove(u);
            }
            em.getTransaction().commit();
        } catch (Exception e) {
            if(em.getTransaction().isActive()) em.getTransaction().rollback();
            e.printStackTrace();
        } finally {
            em.close();
        }
    }

    @Override
    public Unidad findById(Object id) {
        EntityManager em = JPAFactory.getFactory().createEntityManager();
        try {
            return em.find(Unidad.class, id);
        } finally {
            em.close();
        }
    }

    @Override
    public List<Unidad> findAll() {
        EntityManager em = JPAFactory.getFactory().createEntityManager();
        try {
            Query q = em.createQuery("SELECT u FROM Unidad u");
            return q.getResultList();
        } finally {
            em.close();
        }
    }
}