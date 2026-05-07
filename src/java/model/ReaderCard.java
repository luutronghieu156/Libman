package model;

import java.util.Date;

public class ReaderCard {
    private int readerUserId;
    private Date registerDay;

    public ReaderCard() {}

    public ReaderCard(int readerUserId, Date registerDay) {
        this.readerUserId = readerUserId;
        this.registerDay = registerDay;
    }

    public int getReaderUserId() {
        return readerUserId;
    }

    public void setReaderUserId(int readerUserId) {
        this.readerUserId = readerUserId;
    }

    public Date getRegisterDay() {
        return registerDay;
    }

    public void setRegisterDay(Date registerDay) {
        this.registerDay = registerDay;
    }
}
