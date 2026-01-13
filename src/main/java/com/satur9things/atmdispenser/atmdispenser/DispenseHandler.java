package com.satur9things.atmdispenser.atmdispenser;

public interface DispenseHandler {
    void setNext(DispenseHandler handler);
    boolean canHandle(int amount);
    void handle(int amount);
    int getDenomination();
}
