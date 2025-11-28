package com.darty.dao;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.darty.model.dbModel.FraternityAdmin;

public interface FraternityAdminDao extends JpaRepository<FraternityAdmin, Integer>{
    
    boolean existsByFraternityName(String fraternityName);

    Optional<FraternityAdmin> findByFraternityName(String fraternityName);
}
