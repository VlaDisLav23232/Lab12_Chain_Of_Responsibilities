package com.example.atm;

import java.util.ArrayList;
import java.util.List;

public class ATM {
    private final Handler chainHead;

    public ATM(List<Integer> denominations) {
        denominations.sort((a, b) -> Integer.compare(b, a));
        Handler head = null;
        Handler prev = null;
        for (int denom : denominations) {
            Handler h = new DenominationHandler(denom);
            if (head == null) head = h;
            if (prev != null) prev.setNext(h);
            prev = h;
        }
        this.chainHead = head;
    }

    public DispenseResult withdraw(int amount) {
        if (amount <= 0) throw new IllegalArgumentException("Amount must be positive");
        if (chainHead == null) return DispenseResult.impossible(amount);
        Context ctx = new Context(amount);
        chainHead.handle(ctx);
        if (ctx.getRemaining() == 0) {
            return DispenseResult.success(ctx.getDispensed());
        }
        return DispenseResult.partial(ctx.getDispensed(), ctx.getRemaining());
    }

    public static class DispenseResult {
        public final boolean success;
        public final int remaining;
        public final List<Integer> coins;

        private DispenseResult(boolean success, List<Integer> coins, int remaining) {
            this.success = success;
            this.coins = coins;
            this.remaining = remaining;
        }

        public static DispenseResult success(List<Integer> coins) {
            return new DispenseResult(true, new ArrayList<>(coins), 0);
        }

        public static DispenseResult partial(List<Integer> coins, int remaining) {
            return new DispenseResult(false, new ArrayList<>(coins), remaining);
        }

        public static DispenseResult impossible(int amount) {
            return new DispenseResult(false, new ArrayList<>(), amount);
        }
    }
}
