package com.example;

import org.junit.Assert;
import org.junit.Test;
import java.util.List;
public class FelineTest {

    //Проверяем, что метод возвращает правильный список еды
    @Test
    public void eatMeatCorrectTest() throws Exception{
        Feline feline = new Feline();
        List<String> food = feline.eatMeat();
        Assert.assertEquals(List.of("Животные", "Птицы", "Рыба"), food);
    }

    //Проверяем принадлежность к семейству Кошачьих
    @Test
    public void getFamilyOfKittensTest() {
        Feline feline = new Feline();
        Assert.assertEquals("Кошачьи", feline.getFamily());
    }
    //Проверяем, что метод возвращаем переданное количество котят
    @Test
    public void getKittensTest() {
        Feline feline = new Feline();
        Assert.assertEquals( 5,feline.getKittens(5));
    }

    //Проверяем, что метод возвращает 1 котенка по умолчанию
    @Test
    public void getKittenValueTest() {
        Feline feline = new Feline();
        Assert.assertEquals(1,feline.getKittens());
    }
}