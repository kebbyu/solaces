package com.example.solaces_rest_gql;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import com.example.solaces_rest_gql.services.PostService;
import com.example.solaces_rest_gql.services.UserService;

@SpringBootApplication
public class SolacesRestGqlApplication {

	public static void main(String[] args) {
		ApplicationContext context = SpringApplication.run(SolacesRestGqlApplication.class, args);
		var userService = context.getBean(UserService.class);
		// var connectionService = context.getBean(ConnectionService.class);
		var user = userService.fetchUserById(1L);
		var postService = context.getBean(PostService.class);
		System.out.println(postService.fetchUserPosts(user));
	}
}
