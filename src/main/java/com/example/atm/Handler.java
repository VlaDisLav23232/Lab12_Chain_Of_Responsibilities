package com.example.atm;

interface Handler {
    void setNext(Handler next);
    void handle(Context ctx);
}
