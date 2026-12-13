package com.wourkout.demo.service;

import com.wourkout.demo.entity.Exercice;
import com.wourkout.demo.repository.ExerciceRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;
import java.util.Optional;

@Service
public class ExerciceService {

    private final ExerciceRepository repo;

    public ExerciceService(ExerciceRepository repo){

        this.repo=repo;
    }

    public List<Exercice> getExercices(){
        return repo.findAll();
    }
    public Optional<Exercice> getById(Long id){
        return repo.findById(id);
    }

    public Exercice createExercice(Exercice exo){
        return repo.save(exo);
    }

    public Optional<Exercice> update(Long id, Exercice exo ){

        return repo.findById(id).map(existing -> {
            existing.setMuscleGroup(exo.getMuscleGroup());
            existing.setDescription(exo.getDescription());
            existing.setName(exo.getName());

            return repo.save(existing);
        });
    }
    public Boolean delete(Long id){

        if(repo.existsById(id)) {
            repo.deleteById(id);
            return true;
        }
        return false;
    }
}
