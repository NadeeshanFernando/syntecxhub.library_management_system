package com.syntecxhub.library_management_system;

import com.syntecxhub.library_management_system.cli.LibraryCli;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class LibraryManagementSystemApplication implements CommandLineRunner {

	private final LibraryCli libraryCli;

	public LibraryManagementSystemApplication(LibraryCli libraryCli) {
		this.libraryCli = libraryCli;
	}

	public static void main(String[] args) {
		SpringApplication.run(LibraryManagementSystemApplication.class, args);
	}

	@Override
	public void run(String... args) {
		libraryCli.start();
	}
}
