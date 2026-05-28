package com.flora.investment.infrastructure.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import com.flora.investment.infrastructure.entities.InvestorEntity;

public interface InvestorRepository extends JpaRepository<InvestorEntity, Long>, JpaSpecificationExecutor<InvestorEntity>{
  List<InvestorEntity> findByNameContainingIgnoreCase(String name);
}