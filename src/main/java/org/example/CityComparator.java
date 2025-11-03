package org.example;

import java.util.Comparator;

public class CityComparator implements Comparator<Hotel> {
    @Override
    public int compare(Hotel h1, Hotel h2) {
        return h1.getCity().compareTo(h2.getCity());
    }
}