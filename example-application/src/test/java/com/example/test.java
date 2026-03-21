package com.example;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

/**
 * @author zexiao.huang
 * @since 2026/3/21 21:45
 */
@SpringBootTest
public class test {
    @Test
    void tempTest() {
        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
        for (int i = 0; i < 11; i++) {
            String hash = encoder.encode("123456");
            System.out.println(hash);
        }
    }

    public static void main(String[] args) {
        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
        for (int i = 0; i < 11; i++) {
            String hash = encoder.encode("123456");
            System.out.println(hash);
        }
    }

}
