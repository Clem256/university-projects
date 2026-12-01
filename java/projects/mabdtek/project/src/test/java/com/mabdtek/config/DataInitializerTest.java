package com.mabdtek.config;

import com.mabdtek.repository.ComicsRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest
@ActiveProfiles("test")
public class DataInitializerTest {

    @Autowired
    private ComicsRepository comicsRepository;

    @Test
    public void testDataInitialization() {
        long count = comicsRepository.count();
        System.out.println("Comics in DB: " + count);
        assertTrue(count > 0, "Database should be populated by DataInitializer");
    }
}
