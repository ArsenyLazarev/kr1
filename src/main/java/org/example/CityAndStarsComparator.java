package org.example;

import java.util.Comparator;

public class CityAndStarsComparator implements Comparator<Hotel> {
    @Override
    public int compare(Hotel h1, Hotel h2) {
        int cityCompare = h1.getCity().compareTo(h2.getCity());
        if (cityCompare != 0) {
            return cityCompare;
        }
        return Integer.compare(h2.getStars(), h1.getStars());
    }
}
