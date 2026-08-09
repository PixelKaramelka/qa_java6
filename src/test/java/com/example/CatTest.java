package com.example;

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

public class CatTest {

    @Mock
    private Feline feline;
    private Cat cat;

    @Before
    public void init() {
        feline = Mockito.mock(Feline.class); // Создали МОК для класса Feline
        cat = new Cat(feline); // Инициализируем объект Cat
    }
    //Проверяем, что кошка издает звук мяу
    @Test
    public void soundTest() {
        Cat cat= new Cat (feline);
        String expectedSound="Мяу";
        Assert.assertEquals("Кот должен говорить мяу", expectedSound, cat.getSound());
    }

    //Проверка получения еды кошкой
    @Test
    public void getFoodTest() throws Exception {
        List<String> expectedFood = List.of("Животные", "Птицы", "Рыба");
        Mockito.when(feline.eatMeat()).thenReturn(expectedFood);
        Cat cat = new Cat(feline);
        Assert.assertEquals(expectedFood, cat.getFood());
    }
}