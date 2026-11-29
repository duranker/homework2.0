package ru.netology.service;

public class CustomsService {
    public static final int RATE_PER_KG = 100;
    public static int calculateCustoms (int price, int weight) {
        return price / 100 + weight * RATE_PER_KG;
    }
}
