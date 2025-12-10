package com.example.demo.Models;
import jakarta.persistence.Id;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity @Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column (name="user_id")  private
    Integer id=null;

    @Column(nullable = false, unique = true)   private
    String userName;

    public User(Integer id, String userName) {
        super();
        this.id = id;
        this.userName = userName;
    }


    public User() {
        super();
        // TODO Auto-generated constructor stub
    }


    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getUserName() {
        return userName;
    }
    public void setUserName(String userName) {
        this.userName = userName;
    }

    @OneToOne (mappedBy="user")
    private office office;
    @OneToMany(cascade = CascadeType.PERSIST, mappedBy="user")
    @JoinColumn(name = "user_id", nullable = false)
    private List<Account> accounts = new ArrayList<>();

}