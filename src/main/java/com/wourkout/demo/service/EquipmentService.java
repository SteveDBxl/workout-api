package com.wourkout.demo.service;

import com.wourkout.demo.entity.Equipment;
import com.wourkout.demo.repository.EquipmentRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EquipmentService {

    private final EquipmentRepository repo;

    public EquipmentService(EquipmentRepository repo){
        this.repo=repo;
    }

    public List<Equipment> findAll(){
        return repo.findAll();
    }

    public Optional<Equipment> findById(Long id){
        return repo.findById(id);
    }

    public Equipment create(Equipment equipment){
        return repo.save(equipment);
    }

    public Optional<Equipment> update(Long id, Equipment equipment){

        return repo.findById(id).map(existing->{
            existing.setDescription(equipment.getDescription());
            existing.setName(equipment.getName());
            existing.setAvailable(equipment.isAvailable());

            if(equipment.getQuantity()!=null){
            existing.setQuantity(equipment.getQuantity());
            }

            return repo.save(existing);
        });
    }

    public Boolean delete(Long id){
        if(repo.existsById(id)){
            repo.deleteById(id);
            return true;
        }
        return false;
    }

    public int countAvailable(List<Equipment> equipments){
        int count=0;
        for(int i=0; i<equipments.size();i++){
            if(equipments.get(i).isAvailable()){
                count++;
            }
        }
        return count;
    }
}
