package com.diy.app.model;

public class Lecture {

    Long id;
    String name;
    Long price;

    public Lecture() {
    }

    public Lecture(Long id, String name, Long price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setPrice(Long price) {
        this.price = price;
    }

    public Long getPrice() {
        return price;
    }

}
