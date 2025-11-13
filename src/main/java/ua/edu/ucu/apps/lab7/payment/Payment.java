package ua.edu.ucu.apps.lab7.payment;

public interface Payment {
    boolean pay(double price);
    String getDescription();
}
