package model;

public class BookModel {

    private int isbn;
    private String title;
    private String author;
    private String category;
    private int copiesAvailable;
    private double referencePrice;
    private boolean isActive;

    // creation of builders:


    public BookModel() {
    }

    public BookModel(int isbn, String title, String author, String category, int copiesAvailable, double referencePrice, boolean isActive) {
        this.isbn = isbn;
        this.title = title;
        this.author = author;
        this.category = category;
        this.copiesAvailable = copiesAvailable;
        this.referencePrice = referencePrice;
        this.isActive = isActive;
    }

    // creation of setters and getters


    public int getIsbn() {
        return isbn;
    }

    public void setIsbn(int isbn) {
        this.isbn = isbn;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public int getCopiesAvailable() {
        return copiesAvailable;
    }

    public void setCopiesAvailable(int copiesAvailable) {
        this.copiesAvailable = copiesAvailable;
    }

    public double getReferencePrice() {
        return referencePrice;
    }

    public void setReferencePrice(double referencePrice) {
        this.referencePrice = referencePrice;
    }

    public boolean isActive() {
        return isActive;
    }

    public void setActive(boolean active) {
        isActive = active;
    }

    // creation of toString


    @Override
    public String toString() {
        return "BookModel{" +
                "isbn=" + isbn +
                ", title='" + title + '\'' +
                ", author='" + author + '\'' +
                ", category='" + category + '\'' +
                ", copiesAvailable=" + copiesAvailable +
                ", referencePrice=" + referencePrice +
                ", isActive=" + isActive +
                '}';
    }
}
/*
* isbn int PRIMERY KEY UNIQUE NOT NULL,
title varchar(50) NOT NULL,
author varchar(50) NOT NULL,
category varchar(15),
copiesAvailable int NOT NULL,
referencePrice decimal NOT NULL,
isActive boolean
);
* */