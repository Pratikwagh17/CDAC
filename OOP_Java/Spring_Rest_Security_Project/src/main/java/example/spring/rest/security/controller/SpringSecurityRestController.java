package example.spring.rest.security.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class SpringSecurityRestController {
	@GetMapping("/greet")
	public String doGreet(){
	return "Welcome to Spring Security";
	
	}
	@GetMapping("/regular") //Authentication(Medium)
	public String doRegular() {
		return "Doing Regular work";
	}
	@GetMapping("/admin") // Authentication and authorization(High)
	public String doAdmin() {
		return "Doing Admin work";
	}
}
