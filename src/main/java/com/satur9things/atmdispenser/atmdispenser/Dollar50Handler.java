package com.satur9things.atmdispenser.atmdispenser;

import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Component
@Order(1)
public class Dollar50Handler implements DispenseHandler{
    private DispenseHandler next;

    @Override
    public void setNext(DispenseHandler handler) {
        this.next = handler;
    }

    @Override
    public boolean canHandle(int amount) {
        return amount >= getDenomination();
    }

    @Override
    public void handle(int amount) {
        int count = amount / getDenomination();
        System.out.println("Dispensando " + count + " billetes de $" + getDenomination());
        if (amount%getDenomination() != 0 && next!=null) {
            next.handle(amount % getDenomination());
        }
    }

    @Override
    public int getDenomination() {
        return 50;
    }
}
