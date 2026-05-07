package model;

public class Reader {
    private int userId;
    private int numberOfBorrowedDocument;

    public Reader(int userId) {
        this.userId = userId;
        this.numberOfBorrowedDocument = 0; // mặc định
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public int getNumberOfBorrowedDocument() {
        return numberOfBorrowedDocument;
    }

    public void setNumberOfBorrowedDocument(int numberOfBorrowedDocument) {
        this.numberOfBorrowedDocument = numberOfBorrowedDocument;
    }
}
