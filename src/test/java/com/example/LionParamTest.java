package com.example;

import org.junit.Assert;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;

import java.util.Arrays;
import java.util.Collection;

@RunWith(Parameterized.class)
public class LionParamTest {

    private final String sex;
    private final boolean expectedMane;

    public LionParamTest(String sex, boolean expectedMane) {
        this.sex = sex;
        this.expectedMane = expectedMane;
    }

    @Parameterized.Parameters
    public static Collection<Object[]> data() {
        return Arrays.asList(new Object[][]{
                {"Самец", true},
                {"Самка", false}
        });
    }
//проверка наличия гривы
    @Test
    public void doesHaveManeTest() throws Exception {
        Feline feline = new Feline();

        Lion lion = new Lion(feline, sex);

        Assert.assertEquals(expectedMane, lion.doesHaveMane());
    }
}