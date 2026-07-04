package com.ktab.config;

import org.springframework.cache.CacheManager;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.cache.concurrent.ConcurrentMapCacheManager;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;


@Configuration
@EnableCaching
public class configration implements WebMvcConfigurer{
	@Bean
    public CacheManager cacheManager() {
        return new ConcurrentMapCacheManager("quizCache"); 
    }
}
