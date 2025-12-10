package com.example.demo.Models;
import jakarta.persistence.Id;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.*;

@Entity
@Table(name="account") public
class Account {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column (name="account_id")
    private Integer id=null;
    @Column (name="account_codeNumber")  private
    String codeNumber;
    @ManyToOne
    @JoinColumn(name="user_id") private
    User user;
}