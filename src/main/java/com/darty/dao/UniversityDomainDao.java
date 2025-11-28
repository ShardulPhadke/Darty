package com.darty.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import com.darty.model.dbModel.UniversityDomain;

public interface UniversityDomainDao extends JpaRepository<UniversityDomain, Integer>{
    
    boolean existsByUniversityAndEmailDomain(String university, String emailDomain);
    
}
