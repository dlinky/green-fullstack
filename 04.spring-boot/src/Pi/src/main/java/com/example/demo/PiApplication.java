package com.example.demo;

import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;


@Order(2)
@Component
public class PiApplication implements ApplicationRunner {
	private final Pi pi;

	PiApplication(Pi pi) {
		this.pi = pi;
	}

	@Override
	public void run(ApplicationArguments args) throws Exception {
		System.out.println("PI with 10,000 point = " + pi.calculate(10000));
		System.out.println("PI with 100,000 point = " + pi.calculate(100000));
		System.out.println("PI with 1,000,000 point = " + pi.calculate(1000000));
		System.out.println("PI with 10,000,000 point = " + pi.calculate(10000000));
		System.out.println("PI with 100,000,000 point = " + pi.calculate(100000000));
	}
}
