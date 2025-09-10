package kh.edu.istad.challenge;

import java.time.LocalDate;
import java.util.UUID;

public class Ex4App {
    public static void main(String[] args) {
        Invoice invoice = new Invoice();
        invoice.number = UUID.randomUUID().toString();
        invoice.invioceDate = LocalDate.now();
        invoice.totalAmount = 100;
        invoice.discount = 10;
        double payment = invoice.findPayment();
        System.out.println("Payment : "+ payment);
    }
}
