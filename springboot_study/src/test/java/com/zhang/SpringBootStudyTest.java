package com.zhang;

import com.zhang.entity.Person;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class SpringBootStudyTest {
    @Autowired
    Person person;

    @Test
    public void contextLoads(){
        System.out.println(person);

    }
}
