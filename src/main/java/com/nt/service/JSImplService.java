package com.nt.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nt.entity.JobSeeker;
import com.nt.repository.IJSRepository;
@Service
public class JSImplService implements IJSService {
	
	@Autowired
	private IJSRepository JSRepository;
	
	@Override
	public String saveJobSeeks(JobSeeker js) {
		Integer save = JSRepository.save(js).getId();
		return save+"    the Js recrd is save!!";
	}
	@Override
	public List<JobSeeker> findByaddrsEquals(String addrs) {
		
		return null;
	}

}
