package com.example;

import com.example.atm.ATM;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.Arrays;

public class ATMTest {
    @Test
    void testExactChange() {
        ATM atm = new ATM(Arrays.asList(50, 20, 10, 5, 1));
        ATM.DispenseResult res = atm.withdraw(86);
        assertTrue(res.success);
        assertEquals(0, res.remaining);
        assertEquals(5, res.coins.size());
        // 50,20,10,5,1
        assertTrue(res.coins.containsAll(Arrays.asList(50,20,10,5,1)));
    }

    @Test
    void testImpossibleAmount() {
        ATM atm = new ATM(Arrays.asList(4, 6));
        ATM.DispenseResult res = atm.withdraw(7);
        assertFalse(res.success);
        assertEquals(1, res.remaining); // Greedy leaves remainder 1
    }
}
