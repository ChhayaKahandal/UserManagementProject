package com.mvc.properties;

import java.util.HashMap;
import java.util.Map;
import org.springframework.boot.autoconfigure.EnableAutoConfiguration;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Configuration;


@EnableConfigurationProperties//ha spring boot la sangel ki jya pan goshti amhi ya class mdhe thevlya ahet thanchi kalaji Map gheil.
@ConfigurationProperties("app1")
@Configuration
public class ApplicationProp
{
    private Map<String,String>message=new HashMap<>();

	public ApplicationProp(Map<String, String> message) {
		super();
		this.message = message;
	}

	public ApplicationProp() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Map<String, String> getMessage() {
		return message;
	}

	public void setMessage(Map<String, String> message) {
		this.message = message;
	}
    
    
}
