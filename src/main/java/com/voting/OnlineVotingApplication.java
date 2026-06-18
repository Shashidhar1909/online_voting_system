package com.voting;

import com.voting.model.Candidate;
import com.voting.model.User;
import com.voting.repository.CandidateRepository;
import com.voting.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class OnlineVotingApplication {

	public static void main(String[] args) {
		SpringApplication.run(OnlineVotingApplication.class, args);
	}

	@Bean
	public CommandLineRunner initData(UserRepository userRepository, CandidateRepository candidateRepository) {
		return args -> {
			// Initialize Admin User if not exists
			if (userRepository.findByEmail("admin@voting.com").isEmpty()) {
				User admin = new User("System Admin", "admin@voting.com", "admin123");
				admin.setRole("ADMIN");
				userRepository.save(admin);
				System.out.println(">>> Admin user created: admin@voting.com / admin123");
			}

			// Initialize Candidates if none exist
			if (candidateRepository.count() == 0) {
				candidateRepository.save(new Candidate("John Doe", "Liberal Party"));
				candidateRepository.save(new Candidate("Jane Smith", "Conservative Party"));
				candidateRepository.save(new Candidate("Mike Johnson", "Green Party"));
				System.out.println(">>> Sample candidates initialized.");
			}
		};
	}

}
