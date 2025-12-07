package com.example;

import com.example.Group;
import com.example.Signature;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class StampingTest {
    @Test
    void testGroupStampingHeader() {
        Group<String> group = new Group<>();
        Signature<String> s1 = new Signature<>(arg -> {});
        Signature<String> s2 = new Signature<>(arg -> {});
        group.addTask(s1).addTask(s2);
        group.apply("hello");
        String gid1 = s1.getHeader("groupId");
        String gid2 = s2.getHeader("groupId");
        assertNotNull(gid1);
        assertEquals(gid1, gid2);
        assertNotNull(group.groupUuid);
    }
}
