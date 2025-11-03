package org.example;

import java.util.Comparator;

public class StarsComparator implements Comparator<Hotel> {
    @Override
    public int compare(Hotel h1, Hotel h2) {
        return Integer.compare(h2.getStars(), h1.getStars());
    }
}
