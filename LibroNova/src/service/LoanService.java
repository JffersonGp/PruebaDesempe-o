package service;

import config.DbConfig;
import dao.BookDao;
import dao.LoanDao;
import model.BookModel;
import model.LoanModel;

import java.sql.Connection;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;

public class LoanService {

    private  LoanDao loanDao;
    private  BookDao bookDao;



    public LoanService(LoanDao loanDao, BookDao bookDao) {
        this.loanDao = loanDao;
        this.bookDao = bookDao;
    }

    public LoanService() {

    }


    public void createLoan(int id, int userId, int bookIsbn, String loanDate) throws SQLException{
        this.loanDao.createLoan(id,userId,  bookIsbn, loanDate);
    }

    public List<LoanModel> getAll(){
        return loanDao.getAll();
    }


}
