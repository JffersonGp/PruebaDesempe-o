package dao;

import config.DbConfig;
import model.BookModel;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BookDao {

    public void createBook(int isbn, String title,String author, String category, int copiesAvailable, double referencePrice, boolean isActive) throws SQLException {

        String sql = "INSERT INTO books (int isbn, String title,String author, String category, int copiesAvailable, double referencePrice, boolean isActive)" +
                "VALUES (?,?,?,?,?,?)";
        Connection connection = DbConfig.getConnection();
        if (connection != null){
            try(java.sql.PreparedStatement ps = connection.prepareStatement(sql)){
                ps.setInt(1,isbn);
                ps.setString(2,title);
                ps.setString(3,author);
                ps.setString(4,category);
                ps.setInt(5,copiesAvailable);
                ps.setDouble(6,referencePrice);
                ps.setBoolean(7,isActive);

                int affectedRows = ps.executeUpdate();
                System.out.println("Registro creado. Filas afectadas: " + affectedRows);

            }catch (SQLException e){
                System.out.println("Error al Crear Libro: " + e.getMessage());
            }

        }
    }

    public List<BookModel> getAll(){

        List<BookModel> listBook = new ArrayList<>();
        String sql = "SELECT * FROM books";

        try(Connection db = DbConfig.getConnection();

            Statement st = db.createStatement();
            ResultSet rs = st.executeQuery(sql);
        ){
            while (rs.next()){
                listBook.add(new BookModel(
                        rs.getInt("isbn"),
                        rs.getString("title"),
                        rs.getString("author"),
                        rs.getString("category"),
                        rs.getInt("copiesAvilable"),
                        rs.getDouble("referencePrice"),
                        rs.getBoolean("isActive")
                ));
            }
        }catch (SQLException e){
            System.out.println("Error al obtener Libros: " + e.getMessage());
        }

        return listBook;
    }

    public BookModel findById(int isbn){

        String sql = "SELECT * FROM books WHERE isbn=?";
        try {
            BookModel bookModel;
            try(Connection connection = DbConfig.getConnection()){
                try(PreparedStatement ps = connection.prepareStatement(sql)){
                    ps.setInt(1, isbn);
                    ResultSet rs = ps.executeQuery();

                    if(!rs.next()){
                        return null;
                    }
                    bookModel = new BookModel(
                            rs.getInt("isbn"),
                            rs.getString("title"),
                            rs.getString("author"),
                            rs.getString("category"),
                            rs.getInt("copiesAvilable"),
                            rs.getDouble("referencePrice"),
                            rs.getBoolean("isActive")
                    );
                }
            }
            return bookModel;
        }catch (SQLException e){
            System.out.println("Error al buscar Libro: " + e.getMessage());
            return null;
        }
    }

    public boolean updateBookById(BookModel bookModel){

        String sql = "UPDATE books SET title = ?, author = ?, category = ?," +
                "copiesAvailable = ?, referencePrice = ?,  isActive = ?" +
                "WHERE isbn = ?";

        int affectedRows = 0;

        try(Connection connection = DbConfig.getConnection();
            PreparedStatement ps = connection.prepareStatement(sql)){

            ps.setString(1,bookModel.getTitle());
            ps.setString(2,bookModel.getAuthor());
            ps.setString(3,bookModel.getCategory());
            ps.setInt(4,bookModel.getCopiesAvailable());
            ps.setDouble(5,bookModel.getReferencePrice());
            ps.setBoolean(6,bookModel.isActive());
            ps.setInt(7,bookModel.getIsbn());

            affectedRows = ps.executeUpdate();

        }catch (SQLException e){
            System.out.println("Error al Actualizar Libro: " + e.getMessage());
            return false;
        }

        return affectedRows > 0;
    }

    public void delete (int isbn) throws Exception{
        String sql = "DELETE FROM * WHERE isbn=?";
        try (Connection connection = DbConfig.getConnection();
            PreparedStatement ps = connection.prepareStatement(sql)){
            ps.setInt(1, isbn);
            ps.executeUpdate();
        }
    }

}
/*
* private int isbn;
    private String title;
    private String author;
    private String category;
    private int copiesAvailable;
    private double referencePrice;
    private boolean isActive;*/