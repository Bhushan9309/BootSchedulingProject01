package com.nt.report;

import java.util.Date;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class ReportGenerationService {
	//@Scheduled(initialDelay = 2000,fixedDelay = 3000)
	//@Scheduled(fixedDelay = 3000)
	//@Scheduled(fixedDelayString = "3000")
	//@Scheduled
	//@Scheduled(initialDelay  = 2000,fixedDelay = 3000)
	//@Scheduled(initialDelay  = 2000,fixedRate = 3000,fixedDelay = 3000)
	//@Scheduled(initialDelay  = 2000,fixedDelay = 3000)
	
	//@Scheduled(cron = "20 * * * * *")
	//@Scheduled(cron = "20 59 00 7 * *")
	//@Scheduled(cron = "40 04 01 7 12 SUN")
	@Scheduled(cron = "40 8,9 01 7 12 SUN")
	public void showReport() {
		System.out.println("Sales Report On ==> "+new Date());
	}
	
	/*@Scheduled(initialDelay  = 2000,fixedDelay = 4000)
	public void showReport1() {
		System.out.println("Attendance Report On ==> "+new Date() + " Thread Name ==> "+Thread.currentThread().getName());
	}*/

}
