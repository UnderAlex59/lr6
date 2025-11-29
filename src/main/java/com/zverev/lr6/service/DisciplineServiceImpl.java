package com.zverev.lr6.service;

import com.zverev.lr6.dao.DisciplineDAO;
import com.zverev.lr6.entity.Discipline;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Transactional
public class DisciplineServiceImpl implements DisciplineService {
    @Autowired
    DisciplineDAO disciplineDAO;

    @Override
    public List<Discipline> getAllDisciplines() {
        return disciplineDAO.getAllDiscipline();
    }

    @Override
    public Discipline saveDiscipline(Discipline discipline) {
        return disciplineDAO.saveDiscipline(discipline);
    }

    @Override
    public Discipline getDiscipline(int id) {
        return disciplineDAO.getDiscipline(id);
    }

    @Override
    public void deleteDiscipline(int id) {
        disciplineDAO.deleteDiscipline(id);
    }
}
