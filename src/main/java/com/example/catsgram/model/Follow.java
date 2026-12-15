package com.example.catsgram.model;

public class Follow {
    private String idFollow1;
    private String idFollow2;

    public Follow() {}

    public Follow(String idFollow1, String idFollow2) {
        this.idFollow1 = idFollow1;
        this.idFollow2 = idFollow2;
    }

    public String getIdFollow1() {
        return idFollow1;
    }

    public void setIdFollow1(String idFollow1) {
        this.idFollow1 = idFollow1;
    }

    public String getIdFollow2() {
        return idFollow2;
    }

    public void setIdFollow2(String idFollow2) {
        this.idFollow2 = idFollow2;
    }
}
