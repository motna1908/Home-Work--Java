package kh.edu.istad.challenge;

import java.time.LocalDateTime;

public class Ex2App {
    public static void main(String[] args) {
        Food food = new Food();
        food.name = "Pizza";
        food.price = 12;
        food.expiredAt = LocalDateTime.of(2025,9,8,5,4);
        food.canEat();
        long expiredDays = food.showExpireDays();
        System.out.println("ExpiredDays :" + expiredDays);
    }
}
