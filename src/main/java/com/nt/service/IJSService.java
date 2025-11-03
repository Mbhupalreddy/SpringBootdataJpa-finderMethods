package com.nt.service;

import java.util.List;

import com.nt.entity.JobSeeker;

public interface IJSService {
	public String saveJobSeeks(JobSeeker js);
	public List<JobSeeker> findByaddrsEquals(String addrs);

}
