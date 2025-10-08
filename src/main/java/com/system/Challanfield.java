package com.system;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;
@Entity
@Table(name = "admin_system")
public class Challanfield {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Column(name = "name")
    private String name;

    @Column(name = "age")
    private Integer age;

    private String violatorEmail;
    private String paymentStatus;



    @Column(name = "place")
    private String place;

    @Column(name = "license_number")
    private Integer license_number;

    @Column(name = "vehicle_number")
    private String vehicle_number;

    @Column(name = "vehicle_type")
    private String vehicle_type;

    @Column(name = "created_by")
    private String created_by;

    @Column(name = "challan_type")
    private String challan_type;

    @Column(name = "challan_rate")
    private Integer challan_rate ;

    public Integer getChallan_rate() {
        return challan_rate;
    }

    public Integer getAge() {
        return age;
    }

    public void setAge(Integer age) {
        this.age = age;
    }

    public void setChallan_rate(Integer challan_rate) {
        this.challan_rate = challan_rate;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPlace() {
        return place;
    }

    public void setPlace(String place) {
        this.place = place;
    }

    public Integer getLicense_number() {
        return license_number;
    }

    public void setLicense_number(Integer license_number) {
        this.license_number = license_number;
    }

    public String getVehicle_number() {
        return vehicle_number;
    }

    public void setVehicle_number(String vehicle_number) {
        this.vehicle_number = vehicle_number;
    }

    public String getVehicle_type() {
        return vehicle_type;
    }

    public void setVehicle_type(String vehicle_type) {
        this.vehicle_type = vehicle_type;
    }

    public String getCreated_by() {
        return created_by;
    }

    public void setCreated_by(String created_by) {
        this.created_by = created_by;
    }

    public String getChallan_type() {
        return challan_type;
    }

    public void setChallan_type(String challan_type) {
        this.challan_type = challan_type;
    }
    public String getViolatorEmail() {
        return violatorEmail;
    }

    public void setViolatorEmail(String violatorEmail) {
        this.violatorEmail = violatorEmail;
    }

    public String getPaymentStatus() {
        return paymentStatus;
    }

    public void setPaymentStatus(String paymentStatus) {
        this.paymentStatus = paymentStatus;
    }
}
