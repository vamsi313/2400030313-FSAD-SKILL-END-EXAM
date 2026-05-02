package com.klef.fsad.exam;

import javax.persistence.*;
import java.util.Date;

@Entity
@Table(name = "restaurant")
public class Restaurant {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private int id;

    @Column(name = "name", length = 100, nullable = false)
    private String name;

    @Temporal(TemporalType.DATE)
    @Column(name = "established_date")
    private Date date;

    @Column(name = "status", length = 50)
    private String status;
    
    @Column(name = "cuisine", length = 100)
    private String cuisine;

    public Restaurant() {
    }

    public Restaurant(String name, Date date, String status, String cuisine) {
        this.name = name;
        this.date = date;
        this.status = status;
        this.cuisine = cuisine;
    }


    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getCuisine() {
        return cuisine;
    }

    public void setCuisine(String cuisine) {
        this.cuisine = cuisine;
    }

    @Override
    public String toString() {
        return "Restaurant [id=" + id + ", name=" + name + ", date=" + date + ", status=" + status + ", cuisine=" + cuisine + "]";
    }
}
