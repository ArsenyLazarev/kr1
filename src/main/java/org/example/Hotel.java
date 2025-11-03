package org.example;

import java.util.Objects;

public class Hotel {
    private String city;
    private String name;
    private int stars;

    public Hotel(String city, String name, int stars) {
        this.city = city;
        this.name = name;
        this.stars = stars;
    }

    public String getCity() {
        return city;
    }

    public String getName() {
        return name;
    }

    public int getStars() {
        return stars;
    }

    @Override
    public String toString() {
        return String.format("Город: %-15s Отель: %-20s Звёзды: %d", city, name, stars);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Hotel hotel = (Hotel) obj;
        return stars == hotel.stars &&
                city.equals(hotel.city) &&
                name.equals(hotel.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(city, name, stars);
    }
}