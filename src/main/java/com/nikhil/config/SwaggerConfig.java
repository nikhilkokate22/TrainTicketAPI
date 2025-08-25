package com.nikhil.config;

//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//
//import springfox.documentation.builders.PathSelectors;
//import springfox.documentation.builders.RequestHandlerSelectors;
//import springfox.documentation.spi.DocumentationType;
//import springfox.documentation.spring.web.plugins.Docket;
//import springfox.documentation.swagger2.annotations.EnableSwagger2;

//@Configuration
//@EnableSwagger2
public class SwaggerConfig {  // this configuration class is used only for springfox-swagger2 dependency
//	@Bean
//	public Docket apiDoc() {
//		return new Docket(DocumentationType.SWAGGER_2)
//				.select()
//				.apis(RequestHandlerSelectors.basePackage("com.nikhil.controller")) //Here we tell to swagger to create documentation only for controller package classes
//				.paths(PathSelectors.any())
//				.build();
//	}
}
