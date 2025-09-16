package com.example.org.service;

import com.example.org.data.TrainingRepository;
import com.example.org.model.Trainee;
import com.example.org.model.Training;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class TrainingServiceImpl implements TrainingService {

    private final TrainingRepository trainingDao;

    @Autowired
    public TrainingServiceImpl(TrainingRepository trainingDao) {
        this.trainingDao = trainingDao;
    }

    @Override
    public Training create(Training training) {
        return trainingDao.save(training);
    }

    @Override
    public Optional<Training> select(Long trainingId) {
        return trainingDao.findById(trainingId);
    }

}
