package org.springframework.demo;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

/**
 * @author kaigian
 */
public class Main {
	public static void main(String[] args) {
		AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);
		UserService userService = context.getBean("userService", UserService.class);
		userService.print();
	}
}