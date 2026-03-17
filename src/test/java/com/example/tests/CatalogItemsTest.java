package com.example.tests;

import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit.jupiter.SpringExtension;

import com.example.config.PlaywrightConfig;
import com.example.pages.CatalogPage;

@ExtendWith(SpringExtension.class)
@ContextConfiguration(classes = {PlaywrightConfig.class, CatalogPage.class})
public class CatalogItemsTest {
    
    @Autowired
    private CatalogPage catalogPage;
    
    @Test
    public void testCatalogItems() {
        catalogPage.open();
        
        int count = catalogPage.getProductCount();
        assertTrue(count >= 1, "Нет товаров");
        assertTrue(count > 2, "Товаров меньше 3");
    }
}