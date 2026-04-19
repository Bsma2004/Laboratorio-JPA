package com.example.models;

import java.io.Serializable;
import java.util.Calendar;
import java.util.Set;
import javax.persistence.*;
import javax.xml.bind.annotation.XmlTransient;

@Entity
public class Competitor implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    private String name;
    private String surname;
    private int age;
    private String telephone;
    private String cellphone;
    private String address;
    private String city;
    private String country;
    private boolean winner;
    private String password;

    @Temporal(TemporalType.DATE)
    private Calendar createdAt;

    @Temporal(TemporalType.DATE)
    private Calendar updatedAt;

    @OneToMany(mappedBy = "competitor", cascade = CascadeType.ALL)
    private Set<Producto> products;

    public Competitor() {}

    @PrePersist
    public void prePersist() {
        createdAt = Calendar.getInstance();
        updatedAt = Calendar.getInstance();
    }

    @PreUpdate
    public void preUpdate() {
        updatedAt = Calendar.getInstance();
    }

    // 🔥 IMPORTANTE: evita loop infinito en JSON
    @XmlTransient
    public Set<Producto> getProducts() {
        return products;
    }

    public void setProducts(Set<Producto> products) {
        this.products = products;
    }

    // getters y setters normales

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getSurname() { return surname; }
    public void setSurname(String surname) { this.surname = surname; }

    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }

    public String getTelephone() { return telephone; }
    public void setTelephone(String telephone) { this.telephone = telephone; }

    public String getCellphone() { return cellphone; }
    public void setCellphone(String cellphone) { this.cellphone = cellphone; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }

    public String getCountry() { return country; }
    public void setCountry(String country) { this.country = country; }

    public boolean isWinner() { return winner; }
    public void setWinner(boolean winner) { this.winner = winner; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public Calendar getCreatedAt() { return createdAt; }
    public Calendar getUpdatedAt() { return updatedAt; }
}
