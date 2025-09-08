package com.flipkart.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.flipkart.entity.Flipkart;

public interface FlipkartRepo extends JpaRepository<Flipkart, Integer> {

}
