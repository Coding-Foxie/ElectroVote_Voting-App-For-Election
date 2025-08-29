package com.electrovote.service;

public class DataBootstrap {
	public static void seed(VoteService svc) {
        svc.addCandidate("Aye Win", "Party A", "Experienced leader", "/assets/images/c1.png");
        svc.addCandidate("Mya Hla", "Party B", "New vision for youth", "/assets/images/c2.png");
        svc.addCandidate("Ko Zaw", "Independent", "Community-first approach", "/assets/images/c3.png");
    }
}
