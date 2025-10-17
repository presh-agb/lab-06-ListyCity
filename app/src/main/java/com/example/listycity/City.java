package com.example.listycity;

import java.util.Objects;

/**
 * This is a class that defines a City.
 *
 * Input: Name of the city and the province it belongs to.
 * Output: A City object with a name and province, and the ability to compare cities by name.
 *
 * Features:
 *      - Variables:
 *          - city: The name of the city.
 *          - province: The name of the province.
 *      - Methods:
 *          - City(String city, String province): Constructor to create a City object.
 *          - getCityName(): Returns the name of the city.
 *          - getProvinceName(): Returns the name of the province.
 *          - compareTo(City otherCity): Compares two City objects by their names for sorting.
 */

public class City implements Comparable{

    private String city;
    private String province;
    /**
     * Creates a new City with the specified name and province
     * @param city The name of the city
     * @param province The name of the province
     */
    City(String city, String province){
        this.city = city;
        this.province = province;
    }
    /**
     * Gets the name of the city
     * @return The city name
     */
    String getCityName(){
        return this.city;
    }
    /**
     * Gets the name of the province
     * @return The province name
     */
    String getProvinceName(){
        return this.province;
    }
    /**
     * Compares this city to another city for sorting by city name
     * @param o The other city to compare to
     * @return a negative integer, zero, or a positive integer=
     * city is less than, equal to, or greater than the specified city
     */
    @Override
    public int compareTo(Object o) {
        City city = (City) o;
        return this.city.compareTo(city.getCityName()); // this.city refers to the city name
    }
    // In City class
    /**
     * Checks if this city is equal to another object, (already exists)
     * @param obj the object to compare with
     * @return true if the cities have the same name and province, else false
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        City otherCity = (City) obj;
        return city.equals(otherCity.city) && province.equals(otherCity.province);
    }
    /**
     * Returns a hash code value for  city
     * @return hash code based on city name and province
     */
    @Override
    public int hashCode() {
        return Objects.hash(city, province);
    }

}
