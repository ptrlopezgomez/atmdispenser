package com.satur9things.atmdispenser.atmdispenser;

import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AtmDispenseChain {
    private DispenseHandler head;

    @Autowired
    private List<DispenseHandler> handlers;

    @PostConstruct
    public void buildChain() {
        if (handlers!=null) {
            head = handlers.getFirst();
            for (int i=0; i < handlers.size()-1; i++) {
                handlers.get(i).setNext(handlers.get(i+1));
            }
        }
    }

    public void dispense(int amount) {
        if (head!=null) {
            head.handle(amount);
        } else {
            System.out.println("No se puede dispensar $" + amount);
        }
    }
}
