package com.example.listycity;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
class CityListTest {
    private CityList mockCityList() {
        CityList cityList = new CityList();
        cityList.add(mockCity());
        return cityList;
    }
    private City mockCity() {
        return new City("Edmonton", "Alberta");
    }
    @Test
    void testAdd() {
        CityList cityList = mockCityList();
        assertEquals(1, cityList.getCities().size());
        City city = new City("Regina", "Saskatchewan");
        cityList.add(city);
        assertEquals(2, cityList.getCities().size());
        assertTrue(cityList.getCities().contains(city));
    }
    @Test
    void testAddException() {
        CityList cityList = mockCityList();
        City city = new City("Yellowknife", "Northwest Territories");
        cityList.add(city);
        assertThrows(IllegalArgumentException.class, () -> {
            cityList.add(city);
        });
    }
    @Test
    void testGetCities() {
        CityList cityList = mockCityList();
        // This line checks if the first city in the cityList (retrieved by cityList.getCities().get(0))
        // is the same as the city returned by mockCity()
        assertEquals(0, mockCity().compareTo(cityList.getCities().get(0)));
        // This pushes down the original city
        City city = new City("Charlottetown", "Prince Edward Island");
        cityList.add(city);
        // Now the original city should be at position 1
        assertEquals(0, city.compareTo(cityList.getCities().get(0)));
        assertEquals(0, mockCity().compareTo(cityList.getCities().get(1)));
    }
    @Test
    void testHasCity() {
        CityList cityList = mockCityList();
        City existingCity = mockCity();
        City newCity = new City("Vancouver", "British Columbia");

        // Test that hasCity returns true for a city that's in the list
        assertTrue(cityList.hasCity(existingCity));
        // Test that hasCity returns false for a city that's not in the list
        assertFalse(cityList.hasCity(newCity));
    }

    @Test
    void testDelete() {
        CityList cityList = mockCityList();
        City city = mockCity();

        // Check initial count
        assertEquals(1, cityList.countCities());
        // Delete the city
        cityList.delete(city);
        // Verify the city was removed and count decreased
        assertEquals(0, cityList.countCities());
    }

    @Test
    void testDeleteException() {
        CityList cityList = mockCityList();
        City doesntExistCity = new City("Vancouver", "British Columbia");

        // Test that trying to delete a city that doesn't exist throws an exception
        assertThrows(IllegalArgumentException.class, () -> {
            cityList.delete(doesntExistCity);
        });
    }

    @Test
    void testCountCities() {
        CityList cityList = mockCityList();
        // Test initial count
        assertEquals(1, cityList.countCities());

        City newCity = new City("Vancouver", "British Columbia");
        // Add a city and test count increases
        cityList.add(newCity);
        assertEquals(2, cityList.countCities());

        // Delete a city and test count decreases
        cityList.delete(newCity);
        assertEquals(1, cityList.countCities());
    }

}