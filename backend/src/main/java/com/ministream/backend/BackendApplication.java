package com.ministream.backend;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import com.ministream.backend.entity.SubscriptionPlan; // NAYA IMPORT
import com.ministream.backend.repository.SubscriptionPlanRepository; // NAYA IMPORT
import org.springframework.boot.CommandLineRunner; // NAYA IMPORT
import org.springframework.context.annotation.Bean; // NAYA IMPORT

@SpringBootApplication
public class BackendApplication {

	public static void main(String[] args) {
		SpringApplication.run(BackendApplication.class, args);
	}
	@Bean
	CommandLineRunner initDatabase(SubscriptionPlanRepository planRepository) {
		return args -> {
			// Pehle check karlo ki DB khaali hai ya nahi
			if (planRepository.count() == 0) {
				// Plan 1: Monthly
				SubscriptionPlan monthly = new SubscriptionPlan();
				monthly.setName("Monthly Plan");
				monthly.setPrice(99.0);
				monthly.setDurationInDays(30);
				planRepository.save(monthly);

				// Plan 2: Yearly
				SubscriptionPlan yearly = new SubscriptionPlan();
				yearly.setName("Yearly Plan");
				yearly.setPrice(999.0);
				yearly.setDurationInDays(365);
				planRepository.save(yearly);

				System.out.println(">>> Dummy plans created in database! <<<");
			}
		};
	}
}
