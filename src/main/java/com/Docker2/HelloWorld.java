package com.Docker2;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloWorld {
	@GetMapping(value="get")
	public String get1() {
		return "Helloworld";
	}
}
