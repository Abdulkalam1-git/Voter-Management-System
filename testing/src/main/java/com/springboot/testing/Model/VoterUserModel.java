package com.springboot.testing.Model;

import jakarta.persistence.*;

@Entity
@Table(name = "voter_user_table")
public class VoterUserModel {


                   @Id
                   @GeneratedValue(strategy = GenerationType.IDENTITY)
                   private Integer userId;
                   private String firstName;
                   private String lastName;
                   private Integer age;
                   @JoinColumn(name = "street_id")
                   @ManyToOne
                   private StreetModel streetModel;
               public VoterUserModel(){

               }

    public VoterUserModel(StreetModel streetModel, Integer age, String lastName, String firstName, Integer userId) {
        this.streetModel = streetModel;
        this.age = age;
        this.lastName = lastName;
        this.firstName = firstName;
        this.userId = userId;
    }

    public Integer getUserId() {
        return userId;
    }

    public void setUserId(Integer userId) {
        this.userId = userId;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public Integer getAge() {
        return age;
    }

    public void setAge(Integer age) {
        this.age = age;
    }

    public StreetModel getStreetModel() {
        return streetModel;
    }

    public void setStreetModel(StreetModel streetModel) {
        this.streetModel = streetModel;
    }
}
