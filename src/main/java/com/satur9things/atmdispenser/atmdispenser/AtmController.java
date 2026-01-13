package com.satur9things.atmdispenser.atmdispenser;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/atm")
public class AtmController {

    @Autowired
    private AtmDispenseChain chain;

    @GetMapping("/dispense")
    public String dispense(@RequestParam int amount) {
        chain.dispense(amount);
        return "Dispensed $" + amount;
    }
}
