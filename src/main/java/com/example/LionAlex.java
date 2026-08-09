package com.example;

import java.util.List;

public class LionAlex extends Lion {

    public LionAlex(Feline feline) throws Exception {
        super(feline, "Самец");
    }

    public List<String> getFriends() throws Exception {
        return List.of(
                "Марти",
                "Глория",
                "Мелман"
        );
    }

    public String getPlaceOfLiving() throws Exception {
        return "Нью-Йоркский зоопарк";
    }

    @Override
    public int getKittens() {
        return 0;
    }
}