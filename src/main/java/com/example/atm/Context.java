package com.example.atm;

import java.util.ArrayList;
import java.util.List;

class Context {
    private int remaining;
    private final List<Integer> dispensed = new ArrayList<>();

    Context(int amount) {
        this.remaining = amount;
    }

    int getRemaining() {
        return remaining;
    }

    void decrease(int by) {
        remaining -= by;
    }

    void addCoin(int denom) {
        dispensed.add(denom);
    }

    List<Integer> getDispensed() {
        return dispensed;
    }
}
