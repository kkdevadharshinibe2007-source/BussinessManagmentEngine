
package com.business.service;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import java.util.function.Predicate;

public class GenericOperations {

    // Generic method to filter data
    public static <T> List<T> filter(
            Collection<T> data,
            Predicate<T> condition) {

        List<T> result = new ArrayList<>();

        for (T item : data) {
            if (condition.test(item)) {
                result.add(item);
            }
        }

        return result;
    }

    // Generic method to sort data
    public static <T> List<T> sort(
            Collection<T> data,
            Comparator<T> comparator) {

        List<T> result = new ArrayList<>(data);

        result.sort(comparator);

        return result;
    }
}
