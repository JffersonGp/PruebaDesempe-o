package dao;

import config.DbConfig;

import model.BookModel;
import model.UserModel;

import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class UserDao {

    public void creteUser(UserModel userModel)throws Exception{
        String sql = "INSERT INTO users (id, name, email, role, createdAt) VALUES (?,?,?,?,?)";

        try(Connection connection = DbConfig.getConnection()){
            try(PreparedStatement ps = connection.prepareStatement(sql)){
                ps.setInt(1,userModel.getId());
                ps.setString(2,userModel.getName());
                ps.setString(3,userModel.getEmail());
                ps.setString(4, userModel.getRole());
                ps.setTimestamp(5, Timestamp.valueOf(userModel.getCreatedAt()));
                ps.executeUpdate();

                int affectedRows = ps.executeUpdate();
                System.out.println("Registro creado. Filas afectadas: " + affectedRows);

            }catch (SQLException e){
                System.out.println("Error al Crear Usuario: " + e.getMessage());
            }
            }
        }


    public List<UserModel> getAll() {

        List<UserModel> listUsers = new ArrayList<>();
        String sql = "SELECT * FROM users";

        try(Connection db = DbConfig.getConnection();

            Statement st = db.createStatement();
            ResultSet rs = st.executeQuery(sql);
        ){
            while (rs.next()){
                listUsers.add(new UserModel(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("email"),
                        rs.getString("role"),
                        rs.getTimestamp("createdAt").toLocalDateTime()

                ));
            }
        }catch (SQLException e){
            System.out.println("Error al obtener Usuraios: " + e.getMessage());
        }

        return listUsers;
    }

    public UserModel findByName(int id){
        String sql = "SELECT *FROM users WHERE id=?";

        try {
            UserModel userModel;
            try(Connection connection = DbConfig.getConnection()){
                try(PreparedStatement ps = connection.prepareStatement(sql)){
                    ps.setInt(1,id);
                    ResultSet rs = ps.executeQuery();

                    if(!rs.next()){
                        return null;
                    }
                    userModel = new UserModel(
                            rs.getInt("id"),
                            rs.getString("name"),
                            rs.getString("email"),
                            rs.getString("role"),
                            rs.getTimestamp("createAt").toLocalDateTime());
                }
            }
            return userModel;
        }catch (SQLException e){
            System.out.println("Error al buscar Usuario: " + e.getMessage());
            return null;
        }
    }

}
/*
* private int id;
    private String name;
    private String email;
    private String role;
    private LocalDateTime createdAt;*/