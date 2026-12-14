package io.externalization.proxy;

import java.io.Serial;
import java.io.Serializable;

/// # ***Demonstrates using th Proxy Pattern to serialize an object***
public class Player2 implements Serializable {

    @Serial
    private static final long serialVersionUID = -5372411087151108206L;

    private Integer level;
    private Integer points;
    private User2 user2Details;

    public Player2() {
    }

    public Player2(Integer level, Integer points, User2 user2Details) {
        this.level = level;
        this.points = points;
        this.user2Details = user2Details;
    }

    /// ***Method to replace the object with a proxy during serialization***
    private Object writeReplace() {
        System.out.println("Inside writeReplace");
        return new PlayerProxy(level, points, user2Details);
    }

    public Integer getLevel() {
        return level;
    }

    public void setLevel(Integer level) {
        this.level = level;
    }

    public Integer getPoints() {
        return points;
    }

    public void setPoints(Integer points) {
        this.points = points;
    }

    public User2 getUserDetails() {
        return user2Details;
    }

    public void setUserDetails(User2 user2Details) {
        this.user2Details = user2Details;
    }

    @Override
    public String toString() {
        return "Player2{" +
                "level=" + level +
                ", points=" + points +
                ", userDetails=" + user2Details +
                '}';
    }
}
