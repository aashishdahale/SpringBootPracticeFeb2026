package com.example.demo.SpringFirst.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.Scope;

import com.example.demo.SpringFirst.Alien;
import com.example.demo.SpringFirst.Computer;
import com.example.demo.SpringFirst.Desktop;
import com.example.demo.SpringFirst.Laptop;

@Configuration
@ComponentScan("com.example.demo")
public class AppConfig {
//
//	@Bean
//	public Alien alien(@Qualifier("desktop") @Autowired Computer com) {
//	public Alien alien(@Autowired Computer com) {
//		Alien obj = new Alien();
//		obj.setAge(25);
//		obj.setCom(com);
//		return obj;
//
//	}

//	@Bean(name ={"com2","desktop1","beast"})
//	@Bean
//	@Scope("prototype")
//	public Desktop desktop() {
//		return new Desktop();
//	}
//
//	@Bean
//	@Primary
//	public Laptop laptop() {
//		return new Laptop();
//	}
//
}
