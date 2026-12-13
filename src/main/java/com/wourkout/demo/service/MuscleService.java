package com.wourkout.demo.service;

import com.wourkout.demo.entity.Muscle;
import com.wourkout.demo.repository.MuscleRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class MuscleService {

    private final MuscleRepository repo;

    public MuscleService(MuscleRepository repo){
        this.repo=repo;
    }

    public List<Muscle> getMuscles(){
        return repo.findAll();
    }

    public Optional<Muscle> getById(Long id){
        return repo.findById(id);
    }

    public Muscle create(Muscle muscle){
        return repo.save(muscle);
    }
    public Optional<Muscle> update(Long id, Muscle muscle){

        return repo.findById(id).map(existing ->{
            existing.setName(muscle.getName());
            existing.setDescription((muscle.getDescription()));

            return repo.save(existing);
        });
    }

    public boolean delete(Long id){

        if(repo.existsById(id)) {
            repo.deleteById(id);
            return true;
        }
        return false;
    }

}
