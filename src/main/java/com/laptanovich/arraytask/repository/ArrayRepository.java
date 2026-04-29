package com.laptanovich.arraytask.repository;

import com.laptanovich.arraytask.entity.CustomArray;
import com.laptanovich.arraytask.specification.Specification;
import java.util.Comparator;
import java.util.List;

public interface ArrayRepository {
    void add(CustomArray customArray);

    void remove(CustomArray customArray);

    List<CustomArray> sort(Comparator<? super CustomArray> comparator);

    List<CustomArray> query(Specification specification);
}
