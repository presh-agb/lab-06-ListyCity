package com.example.listycity;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * This is a class that keeps a list of city objects.
 *
 * Input: City objects added using the add() method.
 * Output: A sorted list of City objects by name when getCities() is called.
 *
 * Features:
 *      - Variables:
 *          - cities: A List of City objects.
 *      - Methods:
 *          - add(City city): Adds a city to the list if it does not already exist.
 *          - getCities(): Returns a list of cities sorted by their names.
 */
public class CityList {
    private List<City> cities = new ArrayList<>();

    /**
     * This adds a city to the list if the city does not exist
     * @param city
     * This is a candidate city to add
     */
    public void add(City city) {
        if (cities.contains(city)) {
            throw new IllegalArgumentException();
        }
        cities.add(city);
    }

    /**
     * This returns a sorted list of cities
     * @return
     * Return the sorted list of cities by their names
     */
    public List<City> getCities() {
        List<City> list = cities;
        Collections.sort(list);//throws an error bc Java doesn't know
        // how to compare two City object (City is a custom object)
        //solution: implement a way to compare in CIty class
        return list;
    }
    /**
     * Checks if the  city exists in the list already
     * @param city The city to check for existence in list
     * @return true if the city exists in the list, else false
     */
    public boolean hasCity(City city) {
        return cities.contains(city);
    }
    /**
     * Removes a city from the list
     * @param city The city to remove from the list
     * @throws IllegalArgumentException if the city is not found in the list
     */

    public void delete(City city) {
        if (!cities.contains(city)) {
            throw new IllegalArgumentException();
        }
        cities.remove(city);
    }
    /**
     * Returns the number of cities in the list (int)
     * @return The count of cities in the list
     */
    public int countCities() {
        return cities.size();
    }
}
