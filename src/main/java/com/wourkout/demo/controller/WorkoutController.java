package com.wourkout.demo.controller;

import com.wourkout.demo.dto.WorkoutRequestDTO;
import com.wourkout.demo.dto.WorkoutResponseDTO;
import com.wourkout.demo.service.WorkoutService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/workouts")
public class WorkoutController {

    private final WorkoutService service;

    public WorkoutController(WorkoutService service){
        this.service=service;
    }

    @GetMapping
    public List<WorkoutResponseDTO> findAll(){
        return service.findAllDTO();
    }

    @PostMapping
    public WorkoutResponseDTO create(@RequestBody WorkoutRequestDTO dto ){
        return service.save(dto);
    }
}
