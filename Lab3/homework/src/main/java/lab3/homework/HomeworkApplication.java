
package lab3.homework;

import lab3.homework.injection.InjectionDemo;
import lab3.homework.service.BorrowingService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class HomeworkApplication {

	public static void main(String[] args) {
		SpringApplication.run(HomeworkApplication.class, args);
	}

	@Bean
	CommandLineRunner run(
			InjectionDemo injectionDemo,
			BorrowingService borrowingService) {

		return args -> {
			injectionDemo.runDemo();

			System.out.println("\n--- Library Management Demo ---");

			borrowingService.borrowBook(1, 1);
			//borrowingService.borrowBook(2, 1);
			borrowingService.borrowBook(1, 2);

			try {
				borrowingService.borrowBook(1, 3);
			} catch (Exception e) {
				System.out.println("Expected error: " + e.getMessage());
			}

			borrowingService.returnBook(1, 1);
		};
	}
}
