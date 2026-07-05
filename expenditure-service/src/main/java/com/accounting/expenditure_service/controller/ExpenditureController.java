package com.accounting.expenditure_service.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.accounting.expenditure_service.Util.JwtUtil;
import com.accounting.expenditure_service.entity.ExpenditureEntity;
import com.accounting.expenditure_service.service.ExpenditureService;

import jakarta.servlet.http.HttpServletRequest;

@RestController
@RequestMapping("/api/expenditures")
public class ExpenditureController {

	private final ExpenditureService expenditureService;
	private final JwtUtil jwtUtil;

	public ExpenditureController(ExpenditureService expenditureServiceParams, JwtUtil jwtUtilParams) {
		this.expenditureService = expenditureServiceParams;
		this.jwtUtil = jwtUtilParams;
	}

	// Helper method to extract userId from token
	private Long getUserIdFromToken(HttpServletRequest request) {
		String token = request.getHeader("Authorization").substring(7);
		return jwtUtil.extractUserId(token);
	}

	// c - create
	@PostMapping
	public ResponseEntity<ExpenditureEntity> addExpendinture(@RequestBody ExpenditureEntity expenditure,
			HttpServletRequest request) {
		Long userId = getUserIdFromToken(request);
		expenditure.setUserId(userId);
		return ResponseEntity.ok(expenditureService.addExpenditure(expenditure));
	}

	@GetMapping("/my-expenses")
	public ResponseEntity<List<ExpenditureEntity>> getMyExpenses(HttpServletRequest request) {

		// Get userId from token directly!
		Long userId = getUserIdFromToken(request);

		return ResponseEntity.ok(expenditureService.getAllByUser(userId));
	}

	// R - Get by category
	@GetMapping("/my-expenses/category/{category}")
	public ResponseEntity<List<ExpenditureEntity>> getByCategory(@PathVariable String category,
			HttpServletRequest request) {
		Long userId = getUserIdFromToken(request);
		return ResponseEntity.ok(expenditureService.getByCategory(userId, category));
	}

	// R - Get by month
	@GetMapping("/my-expenses/month/{month}")
	public ResponseEntity<List<ExpenditureEntity>> getByMonth(@PathVariable String month, HttpServletRequest request) {
		Long userId = getUserIdFromToken(request);
		return ResponseEntity.ok(expenditureService.getByMonth(userId, month));
	}

	// R - Get total by user
	@GetMapping("/my-expenses/total")
	public ResponseEntity<Double> getMyTotal(HttpServletRequest request) {
		Long userId = getUserIdFromToken(request);
		return ResponseEntity.ok(expenditureService.getTotalByUser(userId));
	}

	// U - Update
	@PutMapping("/{id}")
	public ResponseEntity<ExpenditureEntity> updateExpenditure(@PathVariable Long id,
			@RequestBody ExpenditureEntity expenditure, HttpServletRequest request) {
		Long userId = getUserIdFromToken(request);
		return ResponseEntity.ok(expenditureService.updateExpenditure(id, userId, expenditure));
	}

	// D - Delete
	@DeleteMapping("/{id}")
	public ResponseEntity<String> deleteExpenditure(@PathVariable Long id, HttpServletRequest request) {
		Long userId = getUserIdFromToken(request);
		expenditureService.deleteExpenditure(id, userId);
		return ResponseEntity.ok("Expenditure " + id + " deleted successfully");
	}

}
