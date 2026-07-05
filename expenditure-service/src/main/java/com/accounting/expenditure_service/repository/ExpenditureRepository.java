package com.accounting.expenditure_service.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.accounting.expenditure_service.entity.ExpenditureEntity;

@Repository
public interface ExpenditureRepository extends JpaRepository<ExpenditureEntity, Long> {
	
	List<ExpenditureEntity> findByUserId(Long userId);

	List<ExpenditureEntity> findByUserIdAndCategory(Long userId, String category);

	List<ExpenditureEntity> findByUserIdAndMonth(Long userId, String month);

}
