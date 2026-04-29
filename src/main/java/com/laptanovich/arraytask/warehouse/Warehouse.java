package com.laptanovich.arraytask.warehouse;

import com.laptanovich.arraytask.entity.ArrayStatistics;

public interface Warehouse {
    void put(int id, ArrayStatistics arrayStatistics);

    ArrayStatistics get(int id);
}