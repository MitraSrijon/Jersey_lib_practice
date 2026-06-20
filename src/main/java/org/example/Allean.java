package org.example;

import jakarta.xml.bind.annotation.XmlRootElement;

@XmlRootElement
public class Allean {

    private int id;
    private String name;
    private int score;

    //Setting the values
    public void setId(int id){
        this.id = id;
    }
    public void setName(String name){
        this.name = name;
    }
    public void setScore(int score) {
        this.score = score;
    }

    //Getting the valuees
    public int getId() {
        return id;
    }
    public String getName() {
        return name;
    }
    public int getScore() {
        return score;
    }
}
