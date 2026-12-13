package com.wourkout.demo.dto;

import com.wourkout.demo.entity.Equipment;

public class EquipmentResponseDTO {

    private Long id;
    private String name;
    private String description;
    private Integer quantity;
    private boolean available;

    public EquipmentResponseDTO(Long id, String name, String description, Integer quantity, boolean available){
        this.id=id;
        this.name=name;
        this.description=description;
        this.available=available;
        this.quantity=quantity;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public boolean isAvailable() {
        return available;
    }

    public EquipmentDTO toDTO(){
        EquipmentDTO dto = new EquipmentDTO();
        dto.setName(this.name);
        dto.setDescription(this.description);
        dto.setQuantity(this.quantity);
        dto.setAvailable(this.available);

        return dto;
    }

    public static EquipmentResponseDTO fromEquipment(Equipment equipment){
         return new EquipmentResponseDTO(equipment.getId(), equipment.getName(), equipment.getDescription(), equipment.getQuantity(), equipment.isAvailable());
    }
}
