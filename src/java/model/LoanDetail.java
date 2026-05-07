/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.util.Date;

public class LoanDetail {
    private int id;
    private String status;
    private Document document;
    private LoanSlip loanSlip;
    private FineSlip fineSlip; 
    private Reader reader;

    
    public LoanDetail() {
    
    }

    public LoanDetail(int id, String status, Document document, LoanSlip loanSlip, FineSlip fineSlip, Reader reader) {
        this.id = id;
        this.status = status;
        this.document = document;
        this.loanSlip = loanSlip;
        this.fineSlip = fineSlip;
        this.reader = reader;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Document getDocument() {
        return document;
    }

    public void setDocument(Document document) {
        this.document = document;
    }

    public LoanSlip getLoanSlip() {
        return loanSlip;
    }

    public void setLoanSlip(LoanSlip loanSlip) {
        this.loanSlip = loanSlip;
    }

    public FineSlip getFineSlip() {
        return fineSlip;
    }

    public void setFineSlip(FineSlip fineSlip) {
        this.fineSlip = fineSlip;
    }

    public Reader getReader() {
        return reader;
    }

    public void setReader(Reader reader) {
        this.reader = reader;
    }
    
    
}

