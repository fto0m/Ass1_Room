package com.example.roomactivity;

import androidx.room.Embedded;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "users")
public class User {
    @PrimaryKey
    public int id;
    public String name;
    public String username;
    public String email;
    public String phone;
    public String website;

    @Embedded(prefix = "addr_")
    public Address address;

    @Embedded(prefix = "comp_")
    public Company company;

    public static class Address {
        public String street;
        public String suite;
        public String city;
        public String zipcode;
        @Embedded(prefix = "geo_")
        public Geo geo;

        @Override
        public String toString() {
            return street + ", " + suite + ", " + city + " (" + zipcode + ")";
        }
    }

    public static class Geo {
        public String lat;
        public String lng;
    }

    public static class Company {
        public String name;
        public String catchPhrase;
        public String bs;
    }
}
