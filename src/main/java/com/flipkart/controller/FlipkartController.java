package com.flipkart.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.flipkart.binding.FlipkartRequest;
import com.flipkart.binding.FlipkartResponse;
import com.flipkart.service.FlipkartService;


@RestController

public class FlipkartController {
	private FlipkartService flipkartService;

	public FlipkartController(FlipkartService flipkartService) {
		this.flipkartService = flipkartService;
	}
	
	@PostMapping("/saveData")
	public ResponseEntity<FlipkartResponse> saveData(@RequestBody FlipkartRequest request) {
		FlipkartResponse saveData = flipkartService.saveData(request);
		return new ResponseEntity<FlipkartResponse>(saveData,HttpStatus.ACCEPTED);
		
		
	}
	@GetMapping("/getId/{id}")
	public ResponseEntity<FlipkartResponse> getIdFlipkart(@PathVariable Integer id) {
		FlipkartResponse id2 = flipkartService.getIdFlipkart(id);
		return new ResponseEntity<FlipkartResponse>(id2,HttpStatus.ALREADY_REPORTED);
	}
	@PutMapping("/updatedData/{id}")
	public ResponseEntity<FlipkartResponse>  updatedFlipkartData(@RequestBody  FlipkartRequest request,@PathVariable Integer id) {
		FlipkartResponse updatedData = flipkartService.updatedFlipkartData(request, id);
		return new ResponseEntity<FlipkartResponse>(updatedData ,HttpStatus.CHECKPOINT);
		
	}
	
	@DeleteMapping("/deleteData/{id}")
	public String  deleteData(@PathVariable Integer id) {
	String deleteData = flipkartService.deleteData(id);
	return deleteData;	
	}
	@GetMapping("/getAllDataFromFlipkart")
	public ResponseEntity<List<FlipkartResponse>>  getAlldata() {
		List<FlipkartResponse> alldata = flipkartService.getAlldata();
		return new ResponseEntity<List<FlipkartResponse>>(alldata,HttpStatus.ACCEPTED);
		
	}

}
