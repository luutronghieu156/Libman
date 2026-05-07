/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.util.Date;

public class FineSlip {
    private String id;
    private Date actualReturnDate;
    private double fee;
    
    private String libraryStaffId;
    private String libraryStaffName;

    public FineSlip() {
    }

    public FineSlip(String id, Date actualReturnDate, double fee, String libraryStaffId, String libraryStaffName) {
        this.id = id;
        this.actualReturnDate = actualReturnDate;
        this.fee = fee;
        this.libraryStaffId = libraryStaffId;
        this.libraryStaffName = libraryStaffName;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public Date getActualReturnDate() {
        return actualReturnDate;
    }

    public void setActualReturnDate(Date actualReturnDate) {
        this.actualReturnDate = actualReturnDate;
    }

    public double getFee() {
        return fee;
    }

    public void setFee(double fee) {
        this.fee = fee;
    }

    public String getLibraryStaffId() {
        return libraryStaffId;
    }

    public void setLibraryStaffId(String libraryStaffId) {
        this.libraryStaffId = libraryStaffId;
    }

    public String getLibraryStaffName() {
        return libraryStaffName;
    }

    public void setLibraryStaffName(String libraryStaffName) {
        this.libraryStaffName = libraryStaffName;
    }
    
    
}
