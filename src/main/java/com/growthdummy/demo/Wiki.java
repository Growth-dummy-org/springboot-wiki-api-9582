package com.growthdummy.demo;

public class Wiki {
    private Long id;
    private String name;
    private String rating;

    public Wiki() {
    }

    public Wiki(Long id, String name) {
        this.id = id;
        this.name = name;
    }

    public String getRating() {
        return rating;
    }

    public void setRating(String rating) {
        this.rating = rating;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
