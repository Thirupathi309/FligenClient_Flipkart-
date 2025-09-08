package com.flipkart.service;

import java.util.List;

import com.flipkart.binding.FlipkartRequest;
import com.flipkart.binding.FlipkartResponse;

public interface FlipkartService {
	
	public FlipkartResponse saveData(FlipkartRequest request);
	
	public FlipkartResponse getIdFlipkart(Integer id);
	
	public FlipkartResponse updatedFlipkartData(FlipkartRequest request, Integer id);
	
	public String deleteData(Integer id);
	
	public List<FlipkartResponse>getAlldata();

}
