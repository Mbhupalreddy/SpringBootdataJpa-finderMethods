package com.nt.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.nt.entity.JobSeeker;

public interface IJSRepository extends JpaRepository<JobSeeker, Integer> {
	
	
   public List<JobSeeker> findByName(String name);
   public List<JobSeeker>findByaddrsEquals(String addrs);
   public List<JobSeeker>readByPercentageBetween(Double min,Double max);
   public List<JobSeeker>findByMobilenoIsNotNull();
   
   
   
}

