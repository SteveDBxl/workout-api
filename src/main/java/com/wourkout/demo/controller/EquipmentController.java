package com.wourkout.demo.controller;

import com.wourkout.demo.dto.EquipmentDTO;
import com.wourkout.demo.dto.EquipmentResponseDTO;
import com.wourkout.demo.entity.Equipment;
import com.wourkout.demo.service.EquipmentService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/equipments")
public class EquipmentController {

    private final EquipmentService service;

    public EquipmentController(EquipmentService service){
        this.service=service;
    }

    @GetMapping
    public List<EquipmentResponseDTO> get(){
        return service.findAll().stream().map(EquipmentResponseDTO::fromEquipment).toList();
    }


    @GetMapping("/{id}")
    public ResponseEntity<EquipmentResponseDTO> getById(@PathVariable Long id){
        return service.findById(id).map(EquipmentResponseDTO::fromEquipment).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<EquipmentResponseDTO> create(@Valid @RequestBody EquipmentDTO dto) {
        Equipment equipmentCreate = dto.toEquipment();
        if(dto.getQuantity()==null){
            equipmentCreate.setQuantity(0);
        }
        Equipment equipmentReturn = service.create(equipmentCreate);

        return ResponseEntity.status(201)
                .body(EquipmentResponseDTO.fromEquipment(equipmentReturn));
    }

    @PutMapping("/{id}")
    public ResponseEntity<EquipmentResponseDTO> update(@PathVariable Long id,@Valid @RequestBody EquipmentDTO dto){
        Equipment equipment = dto.toEquipment();
        return service.update(id,equipment).map(EquipmentResponseDTO::fromEquipment).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id){
        if(service.delete(id)){
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }

}
