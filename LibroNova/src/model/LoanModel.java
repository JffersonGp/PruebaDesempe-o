package model;

public class LoanModel {

    private int id;
    private UserModel userModel;
    private BookModel bookModel;
    private String loanDate;

    public LoanModel() {
    }

    public LoanModel(int id, UserModel userModel, BookModel bookModel, String loanDate) {
        this.id = id;
        this.userModel = userModel;
        this.bookModel = bookModel;
        this.loanDate = loanDate;
    }

    public LoanModel(int id, String userModel, String bookModel, String category) {
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public UserModel getUserModel() {
        return userModel;
    }

    public void setUserModel(UserModel userModel) {
        this.userModel = userModel;
    }

    public BookModel getBookModel() {
        return bookModel;
    }

    public void setBookModel(BookModel bookModel) {
        this.bookModel = bookModel;
    }

    public String getLoanDate() {
        return loanDate;
    }

    public void setLoanDate(String loanDate) {
        this.loanDate = loanDate;
    }

    @Override
    public String toString() {
        return "LoanModel{" +
                "id=" + id +
                ", userModel=" + userModel +
                ", bookModel=" + bookModel +
                ", loanDate='" + loanDate + '\'' +
                '}';
    }
}
