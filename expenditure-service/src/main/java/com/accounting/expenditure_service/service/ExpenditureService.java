package com.accounting.expenditure_service.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.accounting.expenditure_service.entity.ExpenditureEntity;
import com.accounting.expenditure_service.repository.ExpenditureRepository;

@Service
public class ExpenditureService {

	private final ExpenditureRepository expenditureRepository;

	public ExpenditureService(ExpenditureRepository expenditureRepository) {
		this.expenditureRepository = expenditureRepository;
	}


	public ExpenditureEntity addExpenditure(ExpenditureEntity expenditureEntity) {
		return expenditureRepository.save(expenditureEntity);
	}
	
	public List<ExpenditureEntity> getAllByUser(Long userId) {
		return expenditureRepository.findByUserId(userId);
	}

	public ExpenditureEntity getById(Long id) {
		return expenditureRepository.findById(id).orElseThrow(() -> new RuntimeException("Expenditure not found"));
	}

	public List<ExpenditureEntity> getByCategory(Long userId, String category) {
		return expenditureRepository.findByUserIdAndCategory(userId, category);
	}

	public List<ExpenditureEntity> getByMonth(Long userId, String month) {
		return expenditureRepository.findByUserIdAndMonth(userId, month);
	}

	// Update expense
	public ExpenditureEntity updateExpenditure(Long id, Long userId, ExpenditureEntity expenditure) {
		ExpenditureEntity existing = getById(id);
		// Check ownership!
	    if (!existing.getUserId().equals(userId)) {
	        throw new RuntimeException(
	            "You can't update someone else's expense!");
	    }
		existing.setAmount(expenditure.getAmount());
		existing.setCategory(expenditure.getCategory());
		existing.setDescription(expenditure.getDescription());
		existing.setPaymentMode(expenditure.getPaymentMode());
		return expenditureRepository.save(existing);
	}

	public void deleteExpenditure(Long id,Long userId) {
		 ExpenditureEntity existing = getById(id);
		    
		    // Check ownership!
		    if (!existing.getUserId().equals(userId)) {
		        throw new RuntimeException(
		            "You can't delete someone else's expense!");
		    }
		expenditureRepository.deleteById(id);
	}

	public Double getTotalByUser(Long userId) {
		return getAllByUser(userId).stream().mapToDouble(ExpenditureEntity::getAmount).sum();
	}
	
	

}
