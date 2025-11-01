package org.example;

public class Main{
    public static void main(String[] args) {
//      Задание 1.3
        Name name1 = new Name("Клеопатра");
        Name name2 = new Name("Пушкин", "Александр", "Сергеевич");
        Name name3 = new Name("Маяковский", "Владимир");

        System.out.println(name1);
        System.out.println(name2);
        System.out.println(name3);

//      Задание 2.2
        Name_n_Height name_n_height1 = new Name_n_Height(name1,"152");
        Name_n_Height name_n_height2 = new Name_n_Height(name2,"167");
        Name_n_Height name_n_height3 = new Name_n_Height(name3,"189");

        System.out.println(name_n_height1);
        System.out.println(name_n_height2);
        System.out.println(name_n_height3);

//      Задание 2.3
        Name namef1 = new Name("Чудов","Иван");
        Name namef2 = new Name("Чудов","Петр");
        Name namef3 = new Name("Борис");
        namef2.setParent(namef1);
        namef1.setParent(namef3);
        System.out.println(namef1);
        System.out.println(namef2);
        System.out.println(namef3);

//      Задание 3.3

        City city1 = new City("A");
        City city2 = new City("B");
        City city3 = new City("C");
        City city4 = new City("D");
        City city5 = new City("F");
        City city6 = new City("E");

        city1.append(city2.name,5); // a to b
        city1.append(city5.name,1); // a to f
        city1.append(city4.name,6); // a to d

        city2.append(city1.name,5); // b to a
        city2.append(city3.name, 3); // b to c
        city2.append(city5.name, 1); // b to f

        city3.append(city2.name, 3); // c to b
        city3.append(city4.name,4); // c to d;

        city4.append(city3.name,4); // d to c
        city4.append(city6.name, 2); // d to e
        city4.append(city1.name, 6); // d to a

        city5.append(city1.name,1); // f to a
        city5.append(city2.name,1); // f to b
        city5.append(city6.name,2); // f to e

        city6.append(city5.name,2); // e to f
        city6.append(city4.name, 2); // e fo d

        System.out.println(city5);
//        city1.append(city2,5); // A to B price 5
//        city1.append(city5,1); // A to F price 1
//        city1.append(city4,6); // A to D price 6
//
//        city2.append(city3,3); // B to C price 3
//        city2.append(city5,1); // B to F price 1
//
//        city3.append(city4,4); // C to D price 4
//
//        city6.append(city4,2); // E to D price 2
//        city6.append(city5,2); // E to f price 2
//      Задание 4.5
        Name name4 = new Name("Клеопатра");
        Name name5 = new Name("Александр","Сергеевич","Пушкин");
        Name name6 = new Name("Владимир","Маяковский");
        Name name7 = new Name("Христофор","Бонифатьевич");

        System.out.println(name4);
        System.out.println(name5);
        System.out.println(name6);
        System.out.println(name7);
        // Задание 5.2
        Cat barsik = new Cat("Барсик");

        System.out.println(barsik);

        barsik.meow();

        barsik.meow(3);
    }
}
