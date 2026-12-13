package com.wourkout.demo.controller;


import com.wourkout.demo.entity.Exercice;
import com.wourkout.demo.service.ExerciceService;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;


@RestController
@RequestMapping("api/exercices")
public class ExerciceController {

    private final ExerciceService service;

    public ExerciceController(ExerciceService service){
        this.service=service;
    }

    @GetMapping()
    public List<Exercice> getExercices(){
        return service.getExercices();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Exercice> getExerciceById(@PathVariable Long id){
        return service.getById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Exercice create(@RequestBody Exercice exercice){
        return service.createExercice(exercice);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Exercice> update(@PathVariable Long id,@RequestBody Exercice exercice){
        return service.update(id, exercice).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id){
        if(service.delete(id)){
            return ResponseEntity.noContent().build();
        }
        else
            return ResponseEntity.notFound().build();
    }

}
