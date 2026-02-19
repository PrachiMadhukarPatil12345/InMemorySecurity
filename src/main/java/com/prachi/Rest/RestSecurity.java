package com.prachi.Rest;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController

public class RestSecurity
{
	@GetMapping("/welcome")
	public String Welcome()
	{
		return "Welcome To SEcurity 2";
		
	}
	
	@GetMapping("/user")
	public String User ()
	{
		return "Welcome User";
		
	}
	
	@GetMapping("/admin")
	public String Admin()
	{
		return "Welcome Admin";
		
	}
	
	@GetMapping("/contact")
	public String Contact()
	{
		return " 8700531304";
		
	}
	
}
