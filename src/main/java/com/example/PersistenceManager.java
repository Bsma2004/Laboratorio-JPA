package com.example;

import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

public class PersistenceManager {

    private static final PersistenceManager instance = new PersistenceManager();
    private EntityManagerFactory emf;

    public static PersistenceManager getInstance() {
        return instance;
    }

    public EntityManagerFactory getEntityManagerFactory() {
        if (emf == null) {
            emf = Persistence.createEntityManagerFactory("CompetitorsPU");
        }
        return emf;
    }
}