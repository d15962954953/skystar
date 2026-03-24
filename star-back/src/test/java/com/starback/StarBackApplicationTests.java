package com.starback;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import java.util.Date;

@SpringBootTest
class StarBackApplicationTests {

    @Test
     void expTime(){
        System.out.println(new BCryptPasswordEncoder().encode("123456"));
    }

}
