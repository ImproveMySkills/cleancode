package com.improvemyskills.clean_code;

import com.improvemyskills.clean_code.tp1.initial.OrderManager;
import com.improvemyskills.clean_code.tp1.models.Customer;
import com.improvemyskills.clean_code.tp1.models.Order;
import com.improvemyskills.clean_code.tp1.refactored2.OrderService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.math.BigDecimal;

@SpringBootApplication
public class CleanCodeApplication {

	public static void main(String[] args) {
		SpringApplication.run(CleanCodeApplication.class, args);
	}

	public BigDecimal calculateDiscount (Customer customer){
		if(customer.isPremium()){
			return BigDecimal.valueOf(0.20);
		}
		return BigDecimal.ZERO;
	}

	public void sendPromotion(Customer customer){
		if(customer.isPremium()){
			// send premium offer
		}
	}

	public Invoice findbyId(Long id){
		String sql = "";
		//execute la requête
		return null;
	}

	public Customer findbyId(Long id){
		String sql = "";
		//execute la requête
		return null;
	}

	@Bean
    CommandLineRunner runner(OrderService orderService) {

		OrderManager orderManager = new OrderManager();
		return args -> {

			Customer customer =
					new Customer(
							"john@test.com",
							true);

			Order order =
					new Order(
							customer,
							100.0);

			orderManager.processOrder(order);
			//orderService.process(order);
		};
	}
}
