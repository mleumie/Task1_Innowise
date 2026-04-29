package com.laptanovich.arraytask.entity;

import com.laptanovich.arraytask.observer.ArrayEvent;
import com.laptanovich.arraytask.observer.ArrayObserver;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CustomArrayTest {
    private static final Logger logger = LogManager.getLogger();
    private static final int[] ORIGINAL = {1, 2, 3};

    @Test
    void setArray_notifiesObserver() {
        CustomArray array = new CustomArray(ORIGINAL, 1);
        TestObserver observer = new TestObserver();
        array.attach(observer);
        array.setArray(new int[]{4, 5, 6});
        assertTrue(observer.notified);
    }


    static class TestObserver implements ArrayObserver {
        boolean notified = false;
        @Override
        public void actionPerformed(ArrayEvent event) {
            notified = true;
        }
    }
}