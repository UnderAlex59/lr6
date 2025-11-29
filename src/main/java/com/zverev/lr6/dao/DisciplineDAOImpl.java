package com.zverev.lr6.dao;

import com.zverev.lr6.entity.Discipline;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;

@Slf4j
@Repository
public class DisciplineDAOImpl implements DisciplineDAO {
    @Autowired
    EntityManager entityManager;

    @Override
    public List<Discipline> getAllDiscipline() {
        Query query = entityManager.createQuery("from Discipline");
        List<Discipline> disciplines = query.getResultList();
        log.info("getAllDiscipline," + disciplines);
        return disciplines;
    }

    @Override
    public Discipline saveDiscipline(Discipline discipline) {
        return entityManager.merge(discipline);
    }

    @Override
    public Discipline getDiscipline(int id) {
        return entityManager.find(Discipline.class, id);
    }

    @Override
    public void deleteDiscipline(int id) {
        Query query = entityManager.createQuery("delete from Discipline where id=:id");
        query.setParameter("id", id);
        query.executeUpdate();
    }
}
