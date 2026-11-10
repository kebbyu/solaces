package com.solaces_rest_gql;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import com.solaces_rest_gql.post.PostService;
import com.solaces_rest_gql.user.UserService;

@SpringBootApplication
public class SolacesRestGqlApplication {

	public static void main(String[] args) {
		SpringApplication.run(SolacesRestGqlApplication.class, args);
	}
}
