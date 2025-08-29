package com.electrovote.listener;

import com.electrovote.service.DataBootstrap;
import com.electrovote.service.VoteService;

import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.ServletContextListener;
import jakarta.servlet.annotation.WebListener;


/**
 * Initializes VoteService and demo data at application startup.
 */

@WebListener 
public class AppContextListener implements ServletContextListener {
	
	@Override
	public void contextInitialized(ServletContextEvent sce) {
		VoteService voteService = new VoteService();
		DataBootstrap.seed(voteService);
		
		sce.getServletContext().setAttribute("voteService", voteService);
		System.out.println("ElectraVote: VoteService initialized with demo data.");
	}
	
	@Override
	public void contextDestroyed(ServletContextEvent sce) {
		Object obj = sce.getServletContext().getAttribute("voteService");
		if (obj instanceof VoteService) {
			((VoteService) obj).clearAll();
		}
		System.out.println("ElectraVote: contextDestroyed called.");
	}
}
