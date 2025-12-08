package com.springboot.testing.Model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Entity
@Table(name = "street_table")

public class StreetModel {
        @Id
        @GeneratedValue(strategy =GenerationType.SEQUENCE)
         private long streetId;
         private String streetName;
         private String district;
         private String state;
         @JoinColumn(name = "StreetModel")
         @OneToMany
         private List<VoterUserModel> voterUserModels;

         public StreetModel(){

         }

    public StreetModel(long streetId, String streetName, String district, String state, List<VoterUserModel> voterUserModels) {
        this.streetId = streetId;
        this.streetName = streetName;
        this.district = district;
        this.state = state;
        this.voterUserModels = voterUserModels;
    }

    public long getStreetId() {
        return streetId;
    }

    public void setStreetId(long streetId) {
        this.streetId = streetId;
    }

    public String getStreetName() {
        return streetName;
    }

    public void setStreetName(String streetName) {
        this.streetName = streetName;
    }

    public String getDistrict() {
        return district;
    }

    public void setDistrict(String district) {
        this.district = district;
    }

    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }

    public List<VoterUserModel> getVoterUserModels() {
        return voterUserModels;
    }

    public void setVoterUserModels(List<VoterUserModel> voterUserModels) {
        this.voterUserModels = voterUserModels;
    }
}
