package com.uns.dao;

import com.uns.entities.Grupo;
import com.uns.util.JPAFactory;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
import java.util.List;

public class GrupoDao implements DAO<Grupo> {

    @Override
    public void create(Grupo grupo) {
        EntityManager em = JPAFactory.getFactory().createEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(grupo);
            em.getTransaction().commit();
        } catch (Exception e) {
            if(em.getTransaction().isActive()) em.getTransaction().rollback();
            e.printStackTrace();
        } finally {
            em.close();
        }
    }

    @Override
    public void update(Grupo grupo) {
        EntityManager em = JPAFactory.getFactory().createEntityManager();
        try {
            em.getTransaction().begin();
            em.merge(grupo);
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
            Grupo g = em.find(Grupo.class, id);
            if (g != null) em.remove(g);
            em.getTransaction().commit();
        } catch (Exception e) {
            if(em.getTransaction().isActive()) em.getTransaction().rollback();
            e.printStackTrace();
        } finally {
            em.close();
        }
    }

    @Override
    public Grupo findById(Object id) {
        EntityManager em = JPAFactory.getFactory().createEntityManager();
        try {
            return em.find(Grupo.class, id);
        } finally {
            em.close();
        }
    }

    @Override
    public List<Grupo> findAll() {
        EntityManager em = JPAFactory.getFactory().createEntityManager();
        try {
            Query q = em.createQuery("SELECT g FROM Grupo g");
            return q.getResultList();
        } finally {
            em.close();
        }
    }
}