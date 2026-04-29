package com.laptanovich.arraytask.specification;

import com.laptanovich.arraytask.entity.CustomArray;

@FunctionalInterface
public interface Specification {
    boolean specify(CustomArray array);
}
