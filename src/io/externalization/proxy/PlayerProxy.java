package io.externalization.proxy;

import java.io.Serial;
import java.io.Serializable;

/// # ***The Proxy Object that is used during serialization/deserialization***
public class PlayerProxy implements Serializable {

    @Serial
    private static final long serialVersionUID = -7482742086083872096L;

    private Integer level;
    private Integer points;
    private User2 user2Details;

    public PlayerProxy(Integer level, Integer points, User2 user2Details) {
        System.out.println("Creating the Proxy Object");
        this.level = level;
        this.points = points;
        this.user2Details = user2Details;
    }

    /// ***Method  needed for deserialization in the Proxy Pattern***
    private Object readResolve() {
        System.out.println("Inside readResolve");
        return new Player2(level, points, user2Details);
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
}
