package com.example.pages;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.example.locators.CatalogLocators;
import com.microsoft.playwright.Page;

@Component
public class CatalogPage {
    
    @Autowired
    private Page page;
    
    public void open() {
        page.navigate("https://algosstile.github.io/vue-app/index.html");
        page.waitForSelector(CatalogLocators.PRODUCT_CARD);
    }
    
    public int getProductCount() {
        return page.locator(CatalogLocators.PRODUCT_CARD).count();
    }
}