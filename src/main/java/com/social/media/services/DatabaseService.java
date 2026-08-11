package com.social.media.services;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

@Service
public class DatabaseService {

    @PersistenceContext
    private EntityManager entityManager;

    @Transactional
    public void resetTable(){
        entityManager.createNativeQuery("ALTER TABLE social_user ALTER COLUMN id RESTART WITH 1").executeUpdate();
    }
}
