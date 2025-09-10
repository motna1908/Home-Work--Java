package kh.edu.istad.challenge;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class Book {
    String code;
    String title;
    String auothor;
    LocalDate publishedAt;
    public Book(String code,String title,String auothor, LocalDate publishedAt){
        this.code = code;
        this.title = title;
        this.auothor = auothor;
        this.publishedAt = publishedAt;
    }
    public Book(){
       this.code = "Java-B001";
       this.title ="Default Title";
       this.auothor = "ISTAD";
       this.publishedAt = LocalDate.now();
    }
}
