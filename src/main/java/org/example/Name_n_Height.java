package org.example;

public class Name_n_Height extends Name {
    public String height;
    public Name name;
    public Name_n_Height(Name name,String height) {
        super(name.lastName, name.firstName,name.patronymic);
        this.height = height;
        this.name = name;
    }

    @Override
    public String toString() {
        return "Человека с именем " + name.toString() + " имеет рост - " + height;
    }
}
