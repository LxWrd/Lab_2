package org.example;

import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class City {
    public String name;
    public int[] price = new int[4];
    public int count = 0;
    public String[] city_name = new String[4];

    public City (String name) {
        this.name = name;
    }

//    public void append (City name,int price) {
//        // Добавление в список кортеж ссылки на город и цены
//        this.list_city.add(new Pair<>(name,price));
//        name.list_city.add(new Pair<>(this,price));
//    }
//    @Override
//
//    public String toString() {
//        for (Pair obj:this.list_city) {
//            System.out.println(obj);
//        }
//    return "1";
//    }
    public void append (String name,int price) {
        this.city_name[count] = name;
        this.price[count] = price;
        this.count++;
    }
    @Override
    public String toString() {
        StringBuilder representation = new StringBuilder("Город: " + name + "\nСвязанные города:\n");

        for (int i = 0; i < count; i++) {
            if (city_name[i] != null) {
                representation.append("  ").append(city_name[i]).append(": ").append(price[i]).append("\n");
            }
        }

        return representation.toString();
    }
}
