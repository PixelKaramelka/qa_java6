package com.example;

import static org.junit.Assert.*;

import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.mockito.Mock;
import org.mockito.Mockito;
import java.util.List;

public class LionAlexTest {

    @Mock
    private LionAlex lionAlex;
    private Feline feline;

    @Before
    public void init() throws Exception {
        feline = Mockito.mock(Feline.class);
        lionAlex = new LionAlex(feline);
    }
//Проверяем список друзей Алекса
    @Test
    public void getFriendsTest() throws Exception {
        List<String> friends = lionAlex.getFriends();
        assertEquals(List.of("Марти", "Глория", "Мелман"), friends);
    }
//Проверяем место жительства Алекса
    @Test
    public void getPlaceOfLivingTest() throws Exception {
        assertEquals("Нью-Йоркский зоопарк", lionAlex.getPlaceOfLiving());
    }
//Проверяем, что метод возвращает 0
    @Test
    public void getKittensTest() throws Exception {
        LionAlex lionAlex = new LionAlex(feline);

        Assert.assertEquals(0, lionAlex.getKittens());
    }

    //проверяем,что Алекс является самцом и у него есть грива
    @Test
    public void doesHaveManeTest() throws Exception {
        LionAlex lionAlex = new LionAlex(feline);

        Assert.assertTrue(lionAlex.doesHaveMane());
    }
}