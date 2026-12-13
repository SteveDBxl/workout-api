package com.wourkout.demo.controller;


import com.wourkout.demo.entity.Muscle;
import com.wourkout.demo.service.MuscleService;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/muscles")
public class MuscleController {

    private final MuscleService service;

    public MuscleController(MuscleService service){
        this.service=service;

    }

    @GetMapping
    public List<Muscle> get(){
        return service.getMuscles();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Muscle> getById(@PathVariable Long id){
        return service.getById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Muscle create(@RequestBody Muscle muscle){
        return service.create(muscle);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Muscle> update (@PathVariable Long id, @RequestBody Muscle muscle){
        return service.update(id, muscle).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id){
        if(service.delete(id)){
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }

    

}
