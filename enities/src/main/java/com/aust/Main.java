package com.aust;

import com.aust.ext.service.ExtClient;
import com.aust.ext.service.ExtServiceClient;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Profile;
import org.springframework.context.annotation.Scope;
import org.springframework.context.annotation.ScopedProxyMode;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.context.annotation.RequestScope;

@SpringBootApplication
public class Main
{
	public static void main(String[] args)
	{
		SpringApplication.run(Main.class, args);
	}

	@Bean
	public RestTemplate restTemplate()
	{
		return new RestTemplate();
	}

    @Bean()
	@Scope(value = "request",proxyMode = ScopedProxyMode.TARGET_CLASS)
	@Profile("aust")
	public RestTemplate userRestTemplate()
	{
		return new RestTemplate();
	}


    @Bean
	@Profile("test")
	public RestTemplate restTemplate2()
	{
		return new RestTemplate();
	}
//	@Bean
//	public ExtClient extClient()
//	{
//		return new ExtServiceClient();
//	}
}