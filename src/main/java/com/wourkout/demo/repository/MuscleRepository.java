package com.wourkout.demo.repository;

import com.wourkout.demo.entity.Muscle;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MuscleRepository extends JpaRepository<Muscle, Long > {
}
