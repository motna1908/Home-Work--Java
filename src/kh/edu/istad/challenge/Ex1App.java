package kh.edu.istad.challenge;

public class Ex1App {
    public static void main(String[] args) {
        Traingle traingle = new Traingle();
        traingle.base = 12;
        traingle.height = 6.5;
        double area = traingle.findArea();
        System.out.println("Area : "+area);

    }
}
