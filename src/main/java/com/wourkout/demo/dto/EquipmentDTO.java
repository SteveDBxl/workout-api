package com.wourkout.demo.dto;

import com.wourkout.demo.entity.Equipment;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

public class EquipmentDTO {

    @NotBlank(message = "Il faut absolument un nom")
    @Pattern(regexp = "[\\p{L}0-9 -]+", message = "Caractère interdit")
    private String name;
    private String description;
    @Min(value = 0, message = "La quantité doit être supérieure ou égale à 0.")
    private Integer quantity;
    private boolean available;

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

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    public EquipmentDTO(){}

    public EquipmentDTO(String name, String description, Integer quantity, boolean available){
        this.name=name;
        this.description=description;
        this.available=available;
        this.quantity=quantity;

    }

    public Equipment toEquipment(){
            Equipment equipment = new Equipment();
            equipment.setName(this.getName().strip());
            equipment.setDescription(this.getDescription());
            equipment.setQuantity(this.getQuantity());

        equipment.setAvailable(this.isAvailable());

            return equipment;
    }
}
