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
//		var userService = context.getBean(UserService.class);
//		System.out.println(userService.fetchAllUsers());
		// var connectionService = context.getBean(ConnectionService.class);var
//		var user = userService.fetchUserById(1L);
//		var postService = context.getBean(PostService.class);
//		System.out.println(postService.fetchUserPosts(user));
	}
}
