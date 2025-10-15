package dao;

import config.DbConfig;
import model.BookModel;
import model.LoanModel;
import model.UserModel;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class LoanDao {

    public void createLoan(int id, int userId, int bookIsbn, String loanDate) throws SQLException {

        String sql = "INSERT INTO loans (id, userId, bookIsbn, loanDate) VALUES (?,?,?,?)";
        Connection connection = DbConfig.getConnection();

        // Se recomienda usar try-with-resources directamente para la conexión
        if (connection != null) {
            try (java.sql.PreparedStatement ps = connection.prepareStatement(sql)) {
                ps.setInt(1, id);
                ps.setInt(2, userId);    // Corregido a userId
                ps.setInt(3, bookIsbn);  // Corregido a bookIsbn
                ps.setString(4, loanDate);

                int affectedRows = ps.executeUpdate();
                System.out.println("Registro de préstamo creado. Filas afectadas: " + affectedRows);

            } catch (SQLException e) {
                System.out.println("Error al Crear Préstamo: " + e.getMessage());
                throw e; // Relanzar para que la capa Service pueda manejar la transacción
            }
        }
    }

    public List<LoanModel> getAll(){

        List<LoanModel> listLoans= new ArrayList<>();
        String sql = "SELECT * FROM loans";
        try(Connection db = DbConfig.getConnection();

            Statement st = db.createStatement();
            ResultSet rs = st.executeQuery(sql);
        ){
            while (rs.next()){
                listLoans.add(new LoanModel(
                        rs.getInt("id"),
                        rs.getString("userModel"),
                        rs.getString("bookModel"),
                        rs.getString("loanDate")

                ));
            }
        }catch (SQLException e){
            System.out.println("Error al obtener Prestamos: " + e.getMessage());
        }

        return listLoans;
    }



}
