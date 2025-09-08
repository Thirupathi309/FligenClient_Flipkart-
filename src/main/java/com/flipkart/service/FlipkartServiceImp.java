package com.flipkart.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import com.flipkart.binding.FlipkartRequest;
import com.flipkart.binding.FlipkartResponse;
import com.flipkart.entity.Flipkart;
import com.flipkart.repo.FlipkartRepo;


@Service

public class FlipkartServiceImp implements FlipkartService {
	
	private FlipkartRepo flipkartRepo;
	

	public FlipkartServiceImp(FlipkartRepo flipkartRepo) {
		this.flipkartRepo = flipkartRepo;
	}

	@Override
	public FlipkartResponse saveData(FlipkartRequest request) {
		Flipkart flipkart = new Flipkart();
		BeanUtils.copyProperties(request, flipkart);
		
		Flipkart save = flipkartRepo.save(flipkart);
		FlipkartResponse flipkartResponse = new FlipkartResponse();
		BeanUtils.copyProperties(save, flipkartResponse);
		return flipkartResponse;
	}

	@Override
	public FlipkartResponse getIdFlipkart(Integer id) {
		Optional<Flipkart> byId = flipkartRepo.findById(id);
		if(byId.isPresent()) {
			Flipkart flipkart = byId.get();
			
			FlipkartResponse flipkartResponse = new FlipkartResponse();
			BeanUtils.copyProperties(flipkart, flipkartResponse);
			 return flipkartResponse;
		}else {
		return null;
	}
	}

	@Override
	public FlipkartResponse updatedFlipkartData(FlipkartRequest request, Integer id) {
		Optional<Flipkart> byId = flipkartRepo.findById(id);
		if(byId.isPresent()) {
			Flipkart flipkart = byId.get();
			
			
			if(request.getAutomobiles()!=null && !(request.getAutomobiles().isEmpty())) {
				flipkart.setAutomobiles(request.getAutomobiles());
			}
			
			if(request.getElectronics()!=null && !(request.getElectronics().isEmpty())) {
				flipkart.setElectronics(request.getElectronics());
			}
			
			
			if(request.getGrocery()!=null && !(request.getGrocery().isEmpty())) {
				flipkart.setGrocery(request.getGrocery());
			}
			
			if(request.getHomesAndFuniturer()!=null && !(request.getHomesAndFuniturer().isEmpty())) {
				flipkart.setHomesAndFuniturer(request.getHomesAndFuniturer());
			}
			
			if(request.getMobilesAndTablets()!=null && !(request.getMobilesAndTablets().isEmpty())) {
				flipkart.setAutomobiles(request.getAutomobiles());
			}
			
			if(request.getToys()!=null && !(request.getToys().isEmpty())) {
				flipkart.setToys(request.getToys());
			}
			
			if(request.getTwoWheels()!=null && !(request.getTwoWheels().isEmpty())) {
				flipkart.setTwoWheels(request.getTwoWheels());
			}
			
			if(request.getGrocery()!=null && !(request.getGrocery().isEmpty())) {
				flipkart.setGrocery(request.getGrocery());
			}
			 flipkartRepo.save(flipkart);
			 FlipkartResponse flipkartResponse = new FlipkartResponse();
			 BeanUtils.copyProperties(flipkart, flipkartResponse);
			 return flipkartResponse;
			
		}else {
		return null;
	}
	}

	@Override
	public String deleteData(Integer id) {
		Optional<Flipkart> byId = flipkartRepo.findById(id);
		if(byId.isPresent()) {
			Flipkart flipkart = byId.get();
			
			flipkartRepo.delete(flipkart);
			
//			FlipkartResponse flipkartResponse = new FlipkartResponse();
//			BeanUtils.copyProperties(flipkart, flipkartResponse);
//			return flipkartResponse;
			
			return "deletesuccussfully";
		
		}else {
		return null;
	}
	}

	@Override
	public List<FlipkartResponse> getAlldata() {
	    List<Flipkart> all = flipkartRepo.findAll();

	    // use correct type
	    List<FlipkartResponse> responses = new ArrayList<>();
	    for (Flipkart e : all) {
	        FlipkartResponse flipkartResponse = new FlipkartResponse();
	        BeanUtils.copyProperties(e, flipkartResponse);
	        responses.add(flipkartResponse);
	    }

	    return responses;
	}


}
