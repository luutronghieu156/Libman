/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.sql.Date;

public class LoanSlip {
    private int id;
    private int readerUserid;
    private Date borrowedDate;
    private Date expectedReturnDate;
    
    private String readerName;
            
    public LoanSlip() {}

    public LoanSlip(int id, int readerUserid, Date borrowedDate, Date expectedReturnDate, String readerName) {
        this.id = id;
        this.readerUserid = readerUserid;
        this.borrowedDate = borrowedDate;
        this.expectedReturnDate = expectedReturnDate;
        this.readerName = readerName;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getReaderUserid() {
        return readerUserid;
    }

    public void setReaderUserid(int readerUserid) {
        this.readerUserid = readerUserid;
    }

    public Date getBorrowedDate() {
        return borrowedDate;
    }

    public void setBorrowedDate(Date borrowedDate) {
        this.borrowedDate = borrowedDate;
    }

    public Date getExpectedReturnDate() {
        return expectedReturnDate;
    }

    public void setExpectedReturnDate(Date expectedReturnDate) {
        this.expectedReturnDate = expectedReturnDate;
    }

    public String getReaderName() {
        return readerName;
    }

    public void setReaderName(String readerName) {
        this.readerName = readerName;
    }

    
  
}

