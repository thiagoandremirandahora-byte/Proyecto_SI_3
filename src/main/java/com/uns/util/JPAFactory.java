package com.uns.util;

import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class JPAFactory {
    
    private static final String PERSISTENCE_UNIT_NAME = "bdjpa";
    private static EntityManagerFactory factory;

    public static EntityManagerFactory getFactory() {
        if (factory == null) {
            try {
                // Carga forzada del driver para Tomcat
                Class.forName("com.mysql.cj.jdbc.Driver");
                
                factory = Persistence.createEntityManagerFactory(PERSISTENCE_UNIT_NAME);
            } catch (Exception e) {
                System.out.println("ERROR CRÍTICO AL CONECTAR: " + e.getMessage());
                e.printStackTrace();
            }
        }
        return factory;
    }
    
    public static void shutdown() {
        if (factory != null) {
            factory.close();
        }
    }
}