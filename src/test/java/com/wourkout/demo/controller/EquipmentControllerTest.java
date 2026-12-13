package com.wourkout.demo.controller;

import com.wourkout.demo.entity.Equipment;
import com.wourkout.demo.service.EquipmentService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.util.ReflectionTestUtils;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.http.MediaType;

import java.util.List;
import java.util.Objects;
import java.util.Optional;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;

@WebMvcTest(EquipmentController.class)
public class EquipmentControllerTest {

    @Autowired
    MockMvc mockMvc;

    @MockitoBean
    EquipmentService service;

    @Test
    void createWithoutNameReturnsBadRequest() throws Exception{
        String body = """
                {
                "quantity": 2,
                "available": true
                }""";

        mockMvc.perform(post("/api/equipments")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(body))
                .andExpect(status().isBadRequest()).andDo(print()).andExpect(jsonPath("$.errors.name").value("Il faut absolument un nom"));
    }

    @Test
    void createWithoutNegativeQuantityReturnsBadRequest() throws Exception{
        String body = """
                {
                "name":"haltères",
                "quantity": -1,
                "available": true
                }""";

        mockMvc.perform(post("/api/equipments")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(body))
                .andExpect(status().isBadRequest()).andDo(print()).andExpect(jsonPath("$.errors.quantity").value("La quantité doit être supérieure ou égale à 0."));
    }

    @Test
    void createWithValidBodyReturnsCreatedWithId() throws Exception{
        String body = """
                {
                    "name": "Haltères",
                    "quantity":2,
                    "description":"bah haltères frr",
                    "available": true
                }
                """;
        Equipment savedEquipment = new Equipment("Haltères", "Haltères de 10 kg", 2, true);
        ReflectionTestUtils.setField(savedEquipment, "id", 42L);
        when(service.create(any(Equipment.class))).thenReturn(savedEquipment);

        mockMvc.perform(post("/api/equipments")
                .contentType(MediaType.APPLICATION_JSON)
                .content(body))
                .andExpect(status().isCreated()).andDo(print()).andExpect(jsonPath("$.id").value(42L));
    }

    @Test
    void getByIdEquipmentIsMissingReturnNotFound() throws Exception{
        when(service.findById(9999999L)).thenReturn(Optional.empty());
        mockMvc.perform(get("/api/equipments/999999")).andExpect(status().isNotFound()).andDo(print());
        verify(service).findById(999999L);
    }

    @Test
    void getByIdWhenEquipmentExistsReturnOk() throws Exception{
        Equipment savedEquipment = new Equipment("Haltères", "Haltères de 10 kg", 2, true);
        ReflectionTestUtils.setField(savedEquipment, "id", 42L);
        when(service.findById(42L)).thenReturn(Optional.of(savedEquipment));

        mockMvc.perform(get("/api/equipments/42")).andExpect(status().isOk()).andDo(print()).andExpect(jsonPath("$.id").value(42L));
        verify(service).findById(42L);
    }

    @Test
    void getAllReturnsEquipmentList() throws Exception {
        Equipment savedEquipment = new Equipment("Haltères", "Haltères de 10 kg", 2, true);
        ReflectionTestUtils.setField(savedEquipment, "id", 42L);
        when(service.findAll()).thenReturn(List.of(savedEquipment));

        mockMvc.perform(get("/api/equipments"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id").value(42));
    }
}
