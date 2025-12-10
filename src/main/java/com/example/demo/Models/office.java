package com.example.demo.Models;

import jakarta.persistence.Id;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.*;

@Entity

@Table(name="office")
public class office {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column (name="office_id")  private
    Integer id=null;
    @Column (name="office_roomCode")
    private String roomCode;
    @OneToOne (cascade=CascadeType.PERSIST)
    @JoinColumn(name="user_id",referencedColumnName="user_id")
    private User user;
}