package com.prachi.Security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity

public class security 
{
	
	@Bean
	public BCryptPasswordEncoder encoder()
	{
		return new BCryptPasswordEncoder();
	}
	
	
	
	@Bean
	public UserDetailsService Createuser ()
	{
		UserDetails pm = User
		.withUsername("Prachi")
		.password(encoder().encode("1234") )
		.roles("ADMIN")
		.build();
		
		
		UserDetails adi = User
		.withUsername("aditya")
		.password(encoder().encode("4321"))
		.roles("USER")
		.build();
		
		UserDetails Raj = User
		.withUsername("Raj")
		.password(encoder().encode("5555"))
		.roles("USER")
		.build();
		
		UserDetails Sham = User
		.withUsername("Sham")
		.password( encoder().encode ("3333") )
		.roles("USER")
		.build();
		
		UserDetails Vrinda = User
		.withUsername("Vrinda")
		.password( encoder().encode ("2222") )
		.roles("USER")
		.build();
		
		UserDetails prabha = User.withUsername("Prabha")
		.password(encoder().encode("1111"))     
		.roles("USER")
		.build();
		
		UserDetails prutha = User.withUsername("Prutha")
		.password( encoder().encode("6666"))
		.roles("USER")   // ✅ roles are case-sensitive

		.build();
		
		
		return new InMemoryUserDetailsManager( pm,prutha , prabha, Sham,Vrinda, Raj,adi );
		
	}
	
	
	
	
	@Bean
	public SecurityFilterChain manageSecurity(HttpSecurity http)
	{
		http.authorizeHttpRequests(auth ->
		{
			auth.requestMatchers("/welcome").permitAll()
			
		    .requestMatchers("/user").hasAnyRole("USER","ADMIN")
		    
		    .requestMatchers("/admin").hasAnyRole("ADMIN")
		    
		    .requestMatchers("/contact").hasAnyRole("USER","ADMIN")
		    
		    .anyRequest().authenticated();

			
		}
		)
		.formLogin (form->form.permitAll() );
		return http.build();
		
	}
}
