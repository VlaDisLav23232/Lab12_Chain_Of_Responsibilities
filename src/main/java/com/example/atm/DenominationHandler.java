package com.example.atm;

class DenominationHandler implements Handler {
    private final int denom;
    private Handler next;

    DenominationHandler(int denom) {
        if (denom <= 0) throw new IllegalArgumentException("Denomination must be positive");
        this.denom = denom;
    }

    @Override
    public void setNext(Handler next) {
        this.next = next;
    }

    @Override
    public void handle(Context ctx) {
        int count = ctx.getRemaining() / denom;
        for (int i = 0; i < count; i++) {
            ctx.addCoin(denom);
            ctx.decrease(denom);
        }
        if (next != null && ctx.getRemaining() > 0) {
            next.handle(ctx);
        }
    }
}
