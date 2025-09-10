package kh.edu.istad.challenge;

import java.time.LocalDate;

public class Invoice {
    String number;
    LocalDate invioceDate;
    double discount;
    double totalAmount;
    public double findPayment(){
        return totalAmount *((100-discount)/100);
    }
}
