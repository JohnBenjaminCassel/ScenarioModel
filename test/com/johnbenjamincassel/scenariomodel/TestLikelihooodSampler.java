package com.johnbenjamincassel.scenariomodel;

import java.util.Random;

import junit.framework.Assert;

import org.junit.Test;

public class TestLikelihooodSampler {

	@Test
	public void testRangeLikelihood() {
		RangeLikelihood rl = new RangeLikelihood(0.49,0.51);
		Random r = new Random();
		int count = 0;
		for(int i = 0;i < 1000;i++) {
			if(rl.runTrial(r)) {
				count++;
			}
		}
		System.out.println(count);
		Assert.assertTrue(count > 450);
		Assert.assertTrue(count < 550);
	}
	
	@Test
	public void testFuzzyPointLikelihood() {
		FuzzyPointLikelihood fpl = new FuzzyPointLikelihood(0.001, 0.4);
		Random r = new Random();
		int count = 0;
		for(int i = 0;i < 1000;i++) {
			if(fpl.runTrial(r)) {
				count++;
			}
		}
		System.out.println(count);
		Assert.assertTrue(count > 350);
		Assert.assertTrue(count < 450);
	}
}
