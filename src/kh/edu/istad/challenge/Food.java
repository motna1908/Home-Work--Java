package kh.edu.istad.challenge;

import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;

public class Food {
    String name;
    double price;
    LocalDateTime expiredAt;
    public long showExpireDays(){
            LocalDateTime today = LocalDateTime.now();
            return Duration.between(today, expiredAt).toDays();


    }
    public void canEat(){
        LocalDateTime today = LocalDateTime.now();
        if(today.isAfter(expiredAt)){
            System.out.println("It Expired, you can't eat");
        }else {
            System.out.println("Yes you can eat");
        }

    }
}
