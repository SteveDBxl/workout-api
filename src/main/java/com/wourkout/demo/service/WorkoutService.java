package com.wourkout.demo.service;

import com.wourkout.demo.dto.WorkoutRequestDTO;
import com.wourkout.demo.dto.WorkoutResponseDTO;
import com.wourkout.demo.entity.Workout;
import com.wourkout.demo.repository.WorkoutRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class WorkoutService {

    private final WorkoutRepository repo;

    public WorkoutService(WorkoutRepository repo){
        this.repo = repo;
    }

    public List<WorkoutResponseDTO> findAllDTO(){
        return repo.findAll().stream().map(this::mapWorkoutToDto).toList();
    }

    private WorkoutResponseDTO mapWorkoutToDto(Workout workout){
        WorkoutResponseDTO responseDTO = new WorkoutResponseDTO();

        responseDTO.setDurationMinutes(workout.getDurationMinutes());
        responseDTO.setId(workout.getId());
        responseDTO.setDate(workout.getDate());
        responseDTO.setName(workout.getName());

        return responseDTO;
    }

    public WorkoutResponseDTO save(WorkoutRequestDTO dto){
        Workout workout = new Workout();
        workout.setName(dto.getName());
        workout.setDurationMinutes(dto.getDurationMinutes());
        workout.setDate(dto.getDate());

        Workout saved = repo.save(workout);
        return mapWorkoutToDto(saved);
    }

}
