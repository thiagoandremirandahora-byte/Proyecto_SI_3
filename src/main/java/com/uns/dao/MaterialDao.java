package com.uns.dao;

import com.uns.entities.Material;
import com.uns.util.JPAFactory;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
import java.util.List;

public class MaterialDao implements DAO<Material> {

    @Override
    public void create(Material material) {
        EntityManager em = JPAFactory.getFactory().createEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(material);
            em.getTransaction().commit();
        } catch (Exception e) {
            if(em.getTransaction().isActive()) em.getTransaction().rollback();
            e.printStackTrace();
        } finally {
            em.close();
        }
    }

    @Override
    public void update(Material material) {
        EntityManager em = JPAFactory.getFactory().createEntityManager();
        try {
            em.getTransaction().begin();
            em.merge(material);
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
            Material m = em.find(Material.class, id);
            if (m != null) em.remove(m);
            em.getTransaction().commit();
        } catch (Exception e) {
            if(em.getTransaction().isActive()) em.getTransaction().rollback();
            e.printStackTrace();
        } finally {
            em.close();
        }
    }

    @Override
    public Material findById(Object id) {
        EntityManager em = JPAFactory.getFactory().createEntityManager();
        try {
            return em.find(Material.class, id);
        } finally {
            em.close();
        }
    }

    @Override
    public List<Material> findAll() {
        EntityManager em = JPAFactory.getFactory().createEntityManager();
        try {
            Query q = em.createQuery("SELECT m FROM Material m");
            return q.getResultList();
        } finally {
            em.close();
        }
    }
}