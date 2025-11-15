package com.example.servicenowlms.repository;

import com.example.servicenowlms.entity.Module;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ModuleRepository extends JpaRepository<Module, Long> {
}
