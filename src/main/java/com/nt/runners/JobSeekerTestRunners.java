package com.nt.runners;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.nt.entity.JobSeeker;
import com.nt.repository.IJSRepository;
import com.nt.service.IJSService;
//import com.nt.service.IJSService;
@Component
public class JobSeekerTestRunners implements CommandLineRunner {
	
	@Autowired
	private IJSRepository JSRepository;
	
	
	@Autowired
	 private IJSService IJSService;

	@Override
	public void run(String... args) throws Exception {
		/*JobSeeker js=new JobSeeker();
		js.setName("miapal");js.setJsqualif("btech");js.setMobileNo(96666789l);js.setPercentage(45.00);
		
		System.err.println( IJSService.saveJobSeeks(js));
		*/
//		try {
//			List<JobSeeker> list = JSRepository.findByName("miapal");
//			list.forEach(System.out::println);
//		}
//		catch(Exception e) {
//			e.printStackTrace();
//		}
		
			//JSRepository.findByaddrsEquals("mulugu").forEach(System.out::println);//getting data on bases of address
		//JSRepository.readByPercentageBetween(65.0, 100.0).forEach(System.out::println);
		JSRepository.findByMobilenoIsNotNull().forEach(System.out::println);
	}
	

}
