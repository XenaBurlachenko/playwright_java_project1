package com.example.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Scope;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

@Configuration
public class PlaywrightConfig {
    
    @Bean
    @Scope("prototype")
    public Playwright playwright() {
        return Playwright.create();
    }
    
    @Bean
    @Scope("prototype")
    public Browser browser(Playwright playwright) {
        return playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(true));
    }
    
    @Bean
    @Scope("prototype")
    public Page page(Browser browser) {
        return browser.newPage();
    }
}
