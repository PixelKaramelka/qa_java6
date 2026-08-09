package com.example;

import org.hamcrest.MatcherAssert;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.MockitoJUnitRunner;
import java.util.List;
import static org.junit.Assert.*;

@RunWith(MockitoJUnitRunner.class)
public class LionTest {

    @Mock
    private Feline feline;
    private Lion lion;

    @Before
    public void init() throws Exception {
        feline = Mockito.mock(Feline.class);
        lion = new Lion(feline, "Самка");
    }
    //Проверка на корректное количество котят
    @Test
    public void getKittens() throws Exception{
        Lion lion = new Lion(feline, "Самец");
        int expectedCount=3;
        Mockito.when(feline.getKittens()).thenReturn(expectedCount);
        Assert.assertEquals("Некорректное количество котят", expectedCount,lion.getKittens());
    }
    //Проверяем корректный список еды
    @Test
    public void getFoodTest() throws Exception {
        List<String> expectedFood = List.of("Мясо");

        Mockito.when(feline.getFood("Хищник"))
                .thenReturn(expectedFood);

        Lion lion = new Lion(feline, "Самец");

        Assert.assertEquals(expectedFood, lion.getFood());

        Mockito.verify(feline).getFood("Хищник");
    }

    // Проверяем, что у самца есть грива
    @Test
    public void maleHasManeTest() throws Exception {
        Lion lion = new Lion(feline, "Самец");

        Assert.assertTrue(lion.doesHaveMane());
    }

    // Проверяем, что у самки нет гривы
    @Test
    public void femaleHasNoManeTest() throws Exception {
        Lion lion = new Lion(feline, "Самка");

        Assert.assertFalse(lion.doesHaveMane());
    }

    // Проверяем ошибку при некорректном поле животного
    @Test
    public void exceptionSexTest() {
        Exception exception = assertThrows(
                Exception.class,
                () -> new Lion(feline, "Неизвестно")
        );

        String expectedException =
                "Используйте допустимые значения пола животного - самец или самка";

        Assert.assertEquals(expectedException, exception.getMessage());
    }}
