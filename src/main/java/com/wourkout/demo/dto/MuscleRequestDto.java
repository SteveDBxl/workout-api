package com.wourkout.demo.dto;

import com.wourkout.demo.entity.Muscle;

public class MuscleRequestDto {

    private String name;
    private String description;

    public MuscleRequestDto(){}

    public MuscleRequestDto(String name, String description){
        this.name=name;
        this.description=description;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Muscle mapToEntity(){
       Muscle muscle = new Muscle();
       muscle.setName(this.name);
       muscle.setDescription(this.description);

        return muscle;
    }
}
