package com.example.demo;

import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Order(1)
@Component
public class PiNewApplication implements ApplicationRunner {
	private final Pi pi;

	PiNewApplication(Pi pi) {
		this.pi = pi;
	}

	@Override
	public void run(ApplicationArguments args) throws Exception {
		System.out.println("PI with 1 point = " + pi.calculate(1));
		System.out.println("PI with 10 point = " + pi.calculate(10));
		System.out.println("PI with 100 point = " + pi.calculate(100));
		System.out.println("PI with 1,000 point = " + pi.calculate(1000));
		System.out.println("PI with 100,000 point = " + pi.calculate(10000));
	}
}
